# Dossiers
SRC_DIR = .
BIN_DIR = bin

# Trouver tous les fichiers .java
SOURCES := $(shell find $(SRC_DIR) -name "*.java")

# Commandes
JAVAC = javac
JAVA  = java

# Cible par défaut
all: compile

# Compilation
compile:
	mkdir -p $(BIN_DIR)
	$(JAVAC) -d $(BIN_DIR) $(SOURCES)

# Nettoyage
clean:
	rm -rf $(BIN_DIR)
