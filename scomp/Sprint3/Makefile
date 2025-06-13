CC=gcc
CFLAGS=-Wall -g
LDFLAGS=-lm
# CUnit library
LCUNIT=-lcunit

# Target executable
TARGET=./simulation

# Source files for the main simulation
SRCS = main.c csv_parser.c drone_logic.c utils.c process_manager.c simulation_loop.c reporting.c
OBJS = $(SRCS:.c=.o)

# Source files for the test executable
TEST_TARGET=./tests/test_simulation
# Modules needed by test_simulation.c and its helper functions
TEST_MODULE_SRCS = csv_parser.c utils.c simulation_loop.c reporting.c
TEST_MODULE_OBJS = $(TEST_MODULE_SRCS:.c=.o)
TEST_MAIN_SRC = tests/test_simulation.c
TEST_MAIN_OBJ = $(TEST_MAIN_SRC:.c=.o)

# Default target
all: $(TARGET)

$(TARGET): $(OBJS)
	$(CC) $(CFLAGS) -o $(TARGET) $(OBJS) $(LDFLAGS)

# Target for building and running tests
test: $(TEST_TARGET)
	./$(TEST_TARGET)

$(TEST_TARGET): $(TEST_MAIN_OBJ) $(TEST_MODULE_OBJS)
	$(CC) $(CFLAGS) -o $(TEST_TARGET) $(TEST_MAIN_OBJ) $(TEST_MODULE_OBJS) $(LDFLAGS) $(LCUNIT)

# Rule to compile .c files into .o files (generic)
# This rule will be used for all .c files, including test_simulation.c
%.o: %.c
	$(CC) $(CFLAGS) -c $< -o $@

# Clean rule
clean:
	rm -f $(OBJS) $(TEST_MAIN_OBJ) $(TEST_MODULE_OBJS) $(TARGET) $(TEST_TARGET) simulation_report.txt *.gcda *.gcno coverage.info

# Phony targets
.PHONY: all clean test
