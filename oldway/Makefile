# You will have to adjust this!!
INCLUDES = -I /usr/local/jdk-21/include -I /usr/local/jdk-21/include/openbsd

run:	libhello-jni.so CallCFromJava.java
		# java -Djava.library.path=$$(pwd) --enable-native-access=ALL-UNNAMED CallCFromJava.java
		java -Djava.library.path=$$PWD --enable-native-access=ALL-UNNAMED CallCFromJava.java

libhello-jni.so:	libhello-jni.o
	cc -L . -shared $? -o $@

libhello-jni.o:		hello-jni.c CallCFromJava.h
	cc -c ${INCLUDES} hello-jni.c -o libhello-jni.o

CallCFromJava.h:	CallCFromJava.java
	javac -h . CallCFromJava.java

clean:
	rm -f *.o *.so *.class
