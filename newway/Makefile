run:	libhello-ffi.so CallCFromJava.java
		LD_LIBRARY_PATH=$$LD_LIBRARY_PATH:. java --enable-native-access=ALL-UNNAMED CallCFromJava.java

libhello-ffi.so:	libhello-ffi.o
	cc -shared $? -o $@

libhello-ffi.o:		hello-ffi.c
	cc -c hello-ffi.c -o libhello-ffi.o

clean:
	rm -f *.o *.so *.class
