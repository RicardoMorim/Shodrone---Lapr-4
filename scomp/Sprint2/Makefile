CC=gcc
CFLAGS=-Wall -g
LDFLAGS=-lm

# Target executable
TARGET=simulation

# Source files
SRCS = main.c csv_parser.c drone_logic.c utils.c process_manager.c simulation_loop.c reporting.c

# Object files: replace .c with .o
OBJS = $(SRCS:.c=.o)

# Default target
all: $(TARGET)

$(TARGET): $(OBJS)
	$(CC) $(CFLAGS) -o $(TARGET) $(OBJS) $(LDFLAGS)

# Rule to compile .c files into .o files
%.o: %.c
	$(CC) $(CFLAGS) -c $< -o $@

# Clean rule
clean:
	rm -f $(OBJS) $(TARGET)

# Phony targets
.PHONY: all clean
