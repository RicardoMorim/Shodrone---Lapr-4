# Sprint 2 

## Diagrama de componentes da solução

```plaintext
+-------------------------+
|       Main Process      |
|        (main.c)         |
+-------------------------+
           |
           | 1. Processar argumentos da linha de comando
           | 2. Configurar manipuladores de sinais
           v
+-------------------------+
|      CSV Parser         |
|     (csv_parser.c)      |
+-------------------------+
           |
           | 3. Ler parâmetros da simulação (get_simulation_parameters)
           | 4. Carregar dados do cronograma (parse_csv_to_schedule)
           v
+-------------------------+
|    Process Manager      |
|  (process_manager.c)    |
+-------------------------+
           |
           | 5. Criar pipes (create_all_pipes)
           | 6. Criar processos filhos (fork_all_drones)
           |
           |             +-----------------------+
           |             |                       |
           +------------>|  Processos Drone      |
           |             |   (drone_logic.c)     |
           |             |                       |
           |             | - Configurar handlers |
           |             | - Esperar por dados   |
           |             | - Reportar posições   |
           |             +-----------------------+
           |                      ^  |
           |                      |  |
           |                      |  |
           |                 Pipes|  |Pipes
           |                      |  |
           v                      |  |
+-------------------------+       |  |
|   Simulation Loop       |-------+  |
|  (simulation_loop.c)    |<---------|
|  - Histórico 3D         |
|  - Matriz de ativos     |
|  - Deteção colisões     |
|  - Sincronização        |
+-------------------------+
           |
           | 7. Para cada timestep:
           |    - Enviar posições para os drones
           |    - Receber relatórios dos drones
           |    - Verificar colisões
           |    - Registrar eventos
           |    - Enviar sinais (SIGUSR1) para drones em colisão
           v
+-------------------------+
|      Reporting          |
|    (reporting.c)        |
+-------------------------+
           |
           | 8. Imprimir resumo no console
           | 9. Gerar arquivo de relatório detalhado
           v
+-------------------------+
|    Process Manager      |
|  (process_manager.c)    |
+-------------------------+
           |
           | 10. Limpar pipes
           | 11. Esperar por processos filhos (waitpid)
           v
+-------------------------+
|     Main Process        |
|       (main.c)          |
+-------------------------+
           |
           | 12. Libertar memória
           | 13. Finalizar simulação
           v
         [FIM]
```

## Script de movimento usado por um drone

O movimento dos drones é definido por um ficheiro CSV externo ([csv](Sprint2/drones.csv)) que contém todas as posições programadas para todos os drones em cada momento. O script de movimento para cada drone é basicamente a sequência de posições 3D (x, y, z) que o drone deve ocupar em cada passo de tempo.

O formato do ficheiro CSV é o seguinte:

```csv
time,id,pos
0,0,"(-0.45, 0.36, 1.27)"
0,1,"(0.54, 0.15, 9.13)"
0,2,"(2.00, 0.36, 6.26)"
0,3,"(3.50, 0.48, 6.36)"
0,4,"(4.11, -0.44, 8.06)"
0,5,"(5.38, 0.27, 1.29)"
0,6,"(5.78, 0.18, 5.81)"
0,7,"(7.33, -0.18, 4.47)"
0,8,"(7.50, 0.17, 1.02)"
0,9,"(8.63, -0.09, 0.53)"
0,10,"(9.79, -0.28, 3.46)"
0,11,"(10.51, -0.08, 7.99)"
0,12,"(12.34, 0.35, 1.18)"
0,13,"(12.88, 0.16, 1.93)"
0,14,"(13.51, 0.14, 2.80)"
1,0,"(-0.46, 1.28, 2.23)"
1,1,"(0.77, 0.69, 9.05)"
1,2,"(1.57, 0.95, 7.95)"
1,3,"(2.59, 1.12, 9.89)"
1,4,"(3.94, 1.32, 0.64)"
1,5,"(4.64, 1.07, 4.05)"
1,6,"(5.75, 0.52, 4.12)"
1,7,"(7.00, 0.90, 5.48)"
1,8,"(8.44, 0.85, 5.90)"
1,9,"(8.75, 1.20, 7.93)"
1,10,"(9.97, 1.03, 0.31)"
1,11,"(11.19, 1.47, 1.92)"
1,12,"(11.74, 1.31, 6.31)"
1,13,"(12.81, 1.26, 6.40)"
1,14,"(13.78, 0.81, 3.80)"
2,0,"(0.27, 1.73, 9.22)"
2,1,"(1.36, 1.85, 6.67)"
2,2,"(1.73, 1.89, 2.43)"
2,3,"(3.19, 2.39, 5.89)"
2,4,"(4.34, 1.69, 6.60)"
2,5,"(4.98, 1.58, 4.24)"
2,6,"(5.53, 2.36, 8.83)"
2,7,"(7.47, 2.00, 3.77)"
2,8,"(8.03, 2.31, 2.04)"
2,9,"(8.74, 2.21, 7.84)"
2,10,"(9.54, 2.27, 2.28)"
2,11,"(10.96, 1.70, 2.86)"
2,12,"(11.68, 1.83, 0.10)"
2,13,"(12.54, 2.07, 1.02)"
2,14,"(14.33, 2.44, 2.75)"
```

## Descrição da abordagem seguida em cada US

### US261

- O ficheiro main.c lê o ficheiro CSV com os movimentos dos drones e prepara a simulação.
- Para cada drone, é feito fork de um processo filho, criando pipes para comunicação bidirecional.
- Cada processo drone executa o seu ciclo de movimentos, recebendo comandos do processo principal.
- O processo principal gere a simulação e coordena os passos de tempo.

### US262

- Cada processo drone envia atualizações de posição ao processo principal através de um pipe, depois de receber o comando do pai.
- O processo principal armazena as posições numa matriz 3D: tempo | drone | coordenada, onde coordenada representa x, y, z.
- Uma matriz auxiliar tempo | drone, indica se o drone estava ativo nesse instante.
- O histórico completo permite analisar movimentos passados e detetar colisões.

### US263

- A cada passo de tempo, o processo principal compara as posições dos drones ativos.
- Se dois drones ocupam exatamente a mesma posição, é registada uma colisão grave (hard collision) e ambos recebem SIGUSR1.
- Se a distância for inferior ao limiar, mas não igual, é registado um aviso (warning).
- Todos os eventos (colisões e avisos) são registados numa lista dinâmica.
- Se o número de colisões graves atingir o limite, a simulação termina antecipadamente, enviando sinais de terminação.
- Os drones tratam SIGUSR1 bloqueando outros sinais durante o handler e notificam o utilizador.

### US264

- A simulação avança passo a passo: só avança para o próximo tempo após receber todas as posições dos drones ativos.
- Cada drone só envia a sua posição quando recebe o comando do processo principal, garantindo sincronização lógica.
- Isto garante uma simulação realista e sincronizada, refletindo a execução no mundo real.

### US265

- No final da simulação, o reporting.c gera um ficheiro de relatório detalhado.
- O relatório inclui informações sobre colisões, posições finais dos drones e eventos ocorridos.
- O relatório permite ao utilizador avaliar se a figura é segura para ser usada num espetáculo real.

## Autoavaliação de compromisso de cada elemento do grupo no desenvolvimento da solução(0 – 100 %).

| Grupo             | Número  | Auto-avaliação |
|-------------------|---------|----------------|
| Ricardo Morim     | 1230481 | 90%            |
| Ana Filipa Alves  | 1230929 | 75%            |
| Marisa Afonso     | 1231151 | 75%            |
| Gonçalo Fernandes | 1231170 | 75%            |