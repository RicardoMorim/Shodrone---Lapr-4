main: main.o
	gcc -g main.o -z noexecstack -o main

main.o: main.c
	gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o

run: main
	./main

clean:
	rm -f *.o main

debug: main
	gdb -tui ./main
