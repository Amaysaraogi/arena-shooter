SRC_DIR = src
BIN_DIR = bin
SOURCES = $(wildcard $(SRC_DIR)/*.java)

all:
	mkdir -p $(BIN_DIR)
	javac -d $(BIN_DIR) $(SOURCES)

run: all
	java -cp $(BIN_DIR) Main

clean:
	/bin/rm -f $(BIN_DIR)
