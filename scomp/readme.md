# Sprint 3

## Diagrama de componentes da solução

```plaintext
+---------------------------+
|       Main Process        |
|        (main.c)           |
+---------------------------+
           |
           | 1. Processar argumentos e parsing CSV
           | 2. Configurar ambiente híbrido
           v
+---------------------------+
|   Hybrid Simulation Env   |
|  (hybrid_simulation.c)    |
+---------------------------+
           |
           | 3. Criar memória partilhada (shared_memory.c)
           | 4. Inicializar semáforos e mutexes
           |
           |    +-------------------+    +-------------------+    +-------------------+
           |--->| Collision Thread  |--->| Report Thread     |--->| Sync Thread       |
           |    | (US362.1)         |    | (US362.2)         |    | (US362.3)         |
           |    | - Scan positions  |    | - Wait on cond_var|    | - Coordinate      |
           |    | - Detect collisions    | - Log events      |    | - Time steps      |
           |    | - Signal events   |    | - Generate reports|    | - Synchronization |
           |    +-------------------+    +-------------------+    +-------------------+
           |                |                     ^                       |
           |                |                     |                       |
           |                +--[condition vars]---+                       |
           |                                                              |
           |    +---------------------------------------------------------+
           |    |                SHARED MEMORY SEGMENT                    |
           |    |                (shared_memory.h)                      |
           |    |                                                        |
           |    | - DroneData positions[MAX_DRONES]                     |
           |    | - EventRecord events[]                                |
           |    | - Semaphores: step_start_sem, barrier_release_sem     |
           |    | - Mutexes: simulation_mutex, collision_mutex          |
           |    | - Condition Variables: collision_event_cond           |
           |    | - Barrier coordination: drones_at_barrier             |
           |    +---------------------------------------------------------+
           |              ^              ^              ^              ^
           |              |              |              |              |
           |    +---------+    +---------+    +---------+    +---------+
           |    |             |             |             |             |
           v    v             v             v             v             v
    +----------+      +----------+      +----------+      +----------+
    | Drone 0  |      | Drone 1  |      | Drone N  |      | ...      |
    | (Child   |      | (Child   |      | (Child   |      | (Child   |
    | Process) |      | Process) |      | Process) |      | Process) |
    +----------+      +----------+      +----------+      +----------+
         |                 |                 |                 |
         | 5. hybrid_child_lockstep_routine()                  |
         | - Wait step_start_sem                               |
         | - Arrive at barrier                                 |
         | - Wait barrier_release_sem                          |
         | - Process synchronized with ALL drones              |
         +---------------------------------------------------------+

LOCKSTEP SYNCHRONIZATION FLOW (US364):
1. Parent loads timestep data → shared memory
2. Signal ALL drones via step_start_sem
3. Each drone arrives at barrier (arrive_at_lockstep_barrier)
4. Wait until ALL drones reach barrier
5. Release ALL drones via barrier_release_sem
6. Only then proceed to collision detection
7. Generate reports after full synchronization

CONDITION VARIABLE NOTIFICATION (US363):
Collision Thread ──[detect collision]──> collision_event_cond ──> Report Thread
                                                 ↑
                                        [mutex protection]
```

## Script de movimento usado por um drone

O movimento dos drones continua a ser definido por ficheiros CSV externos, mas agora a comunicação é feita através de **memória partilhada** em vez de pipes. 
Os dados são carregados na estrutura `SharedSimulationData` e acedidos por todos os processos drone.

Formato do ficheiro CSV (drones.csv):

```csv
time,id,pos
0,0,"(-0.45, 0.36, 1.27)"
0,1,"(0.54, 0.15, 9.13)"
0,2,"(2.00, 0.36, 6.26)"
0,3,"(3.50, 0.48, 6.36)"
0,4,"(4.11, -0.44, 8.06)"
0,5,"(5.38, 0.27, 1.29)"
...
```

**Sincronização Lockstep por Timestep:**
```
Time 0: 15 drones → ALL wait at barrier → ALL released → Collision detection
Time 1: 15 drones → ALL wait at barrier → ALL released → Collision detection  
Time 2: 15 drones → ALL wait at barrier → ALL released → Collision detection
```

## Descrição da abordagem seguida em cada US

### US361 - Initialize Hybrid Simulation Environment

- **Arquitetura Híbrida**: Combina memória partilhada para comunicação entre processos com multi-threading no processo pai
- **Memória Partilhada**: Criada via `shmget()`/`shmat()` em shared_memory.c com estrutura `SharedSimulationData`
- **Processos Filho**: Cada drone é um processo independente que acede à memória partilhada via `hybrid_child_lockstep_routine`
- **Inicialização**: `initialize_hybrid_environment` configura semáforos process-shared, mutexes e condições para sincronização
- **Gestão de Processos**: `fork()` cria processos drone que se ligam à memória partilhada via `attach_shared_memory`

### US362 - Function-Specific Threads in Parent Process

- **Thread de Deteção de Colisões**: `collision_detection_thread_func` monitoriza continuamente posições na memória partilhada
- **Thread de Relatórios**: `report_generation_thread_func` processa eventos de colisão em tempo real e gera relatórios finais
- **Thread de Sincronização**: `synchronization_thread_func` coordena progressão temporal e comunicação entre threads
- **Sincronização Interna**: Uso de `pthread_mutex_t` e `pthread_cond_t` para coordenação thread-safe entre as funcionalidades
- **Separação de Responsabilidades**: Cada thread tem função específica e opera de forma concorrente e independente

### US363 - Condition Variable Notification Upon Collision

- **Monitorização Contínua**: Thread de colisões verifica `drone_positions` em cada timestep
- **Notificação Imediata**: Ao detetar colisão, sinaliza `collision_event_cond` usando `pthread_cond_signal()`
- **Espera Responsiva**: Thread de relatórios usa `pthread_cond_timedwait()` para resposta imediata aos eventos
- **Thread Safety**: Todas as operações protegidas por `report_mutex` e `collision_mutex`
- **Registo em Tempo Real**: Eventos são processados e registados imediatamente após deteção, mantendo histórico completo

### US364 - Step-by-Step Lockstep Synchronization

- **Sincronização de Barreira**: Implementação de barreira verdadeira onde TODOS os drones devem chegar ao ponto de sincronização antes de QUALQUER um avançar
- **Semáforos Múltiplos**:
    - `step_start_sem`: Sinaliza início de novo timestep
    - `barrier_release_sem`: Liberta drones após sincronização completa
- **Coordenação de Estado**: `drones_at_barrier` e `expected_active_drones` garantem contagem precisa
- **Progressão Lockstep**: `run_hybrid_time_steps_lockstep` coordena progressão temporal síncrona
- **Gestão Dinâmica**: `count_active_drones_for_timestep` adapta barreira ao número real de drones ativos

### US365 - Generate and Store Final Simulation Report

- **Agregação de Dados**: Thread de relatórios recolhe eventos, status dos drones e métricas da memória partilhada
- **Relatório Duplo**:
    - **Console**: `generate_comprehensive_report` - Sumário em tempo real
    - **Ficheiro**: `generate_report_file` - Relatório persistente estruturado
- **Informação Completa**:
    - Total de drones e status individual
    - Eventos detalhados com timestamps e posições exatas
    - Classificação de eventos (hard collision vs proximity warning)
- **Resultado de Validação**: Determinação clara PASS/FAIL baseada em colisões graves
- **Armazenamento Persistente**: Relatório salvo em simulation_report.txt para referência futura

##  Autoavaliação de compromisso de cada elemento do grupo no desenvolvimento da solução(0 – 100 %).

| Grupo             | Número  | Auto-avaliação |
|-------------------|---------|----------------|
| Ricardo Morim     | 1230481 | 90%            |
| Ana Filipa Alves  | 1230929 |  90%             |
| Marisa Afonso     | 1231151 |   90%            |
| Gonçalo Fernandes | 1231170 | 90%              |