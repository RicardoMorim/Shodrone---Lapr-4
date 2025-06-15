CC=gcc
CFLAGS=-Wall -g
LDFLAGS=-lm -lpthread
# CUnit library
LCUNIT=-lcunit

# Target executable (now uses hybrid implementation)
TARGET=./simulation

# Simulation server target
SERVER_TARGET=./simulation_server

# Source files for the hybrid simulation
SRCS = main.c csv_parser.c utils.c reporting.c shared_memory.c hybrid_simulation.c
OBJS = $(SRCS:.c=.o)

# Source files for the simulation server
SERVER_SRCS = simulation_server.c csv_parser.c utils.c reporting.c shared_memory.c hybrid_simulation.c
SERVER_OBJS = $(SERVER_SRCS:.c=.o)

# Source files for the test executable
TEST_TARGET=./tests/test_simulation
# Modules needed by test_simulation.c and its helper functions
TEST_MODULE_SRCS = csv_parser.c utils.c simulation_loop.c reporting.c
TEST_MODULE_OBJS = $(TEST_MODULE_SRCS:.c=.o)
TEST_MAIN_SRC = tests/test_simulation.c
TEST_MAIN_OBJ = $(TEST_MAIN_SRC:.c=.o)

# Default target
all: $(TARGET) $(SERVER_TARGET)

$(TARGET): $(OBJS)
	$(CC) $(CFLAGS) -o $(TARGET) $(OBJS) $(LDFLAGS)

$(SERVER_TARGET): $(SERVER_OBJS)
	$(CC) $(CFLAGS) -o $(SERVER_TARGET) $(SERVER_OBJS) $(LDFLAGS)

# Target for building and running tests
test: $(TEST_TARGET)
	./$(TEST_TARGET)

$(TEST_TARGET): $(TEST_MAIN_OBJ) $(TEST_MODULE_OBJS)
	$(CC) $(CFLAGS) -o $(TEST_TARGET) $(TEST_MAIN_OBJ) $(TEST_MODULE_OBJS) $(LDFLAGS) $(LCUNIT)

# Rule to compile .c files into .o files (generic)
%.o: %.c
	$(CC) $(CFLAGS) -c $< -o $@

# Clean rule
clean:
	rm -f $(OBJS) $(SERVER_OBJS) $(TEST_MAIN_OBJ) $(TEST_MODULE_OBJS) $(TARGET) $(SERVER_TARGET) $(TEST_TARGET) simulation_report.txt temp_simulation_*.csv simulation_report_*.txt *.gcda *.gcno coverage.info

# Phony targets
.PHONY: all clean test
