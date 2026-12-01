run:
	javac Book.java
	javac UserLibrary.java
	javac BookCatalog.java
	javac Menu.java
	javac Main.java
	java Main

debug:
	javac -g -Xlint:all Book.java
	javac -g -Xlint:all UserLibrary.java
	javac -g -Xlint:all BookCatalog.java
	javac -g -Xlint:all Menu.java
	javac -g -Xlint:all Main.java

test:
	javac Book.java
	javac UserLibrary.java
	javac BookCatalog.java
	javac Menu.java
	javac Main.java

clean:
	rm -f *.class

