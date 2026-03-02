import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.util.Optional;
import java.util.function.Consumer;

public class CallCFromJava {
	void main() throws Throwable {

		try (Arena arena = Arena.ofConfined()) {
			SymbolLookup ourLib = SymbolLookup.libraryLookup("libhello-ffi.so", arena);
			Optional<MemorySegment> segment = ourLib.find("greet");
			MemorySegment foreignFuncAddr = segment.get();
			FunctionDescriptor greet_sig= // return and input parameter
					FunctionDescriptor.of(ValueLayout.JAVA_LONG, ValueLayout.ADDRESS);
			MethodHandle greetMethod =
				Linker.nativeLinker().downcallHandle(foreignFuncAddr, greet_sig);
			var ret = (long) greetMethod.invokeExact(arena.allocateFrom("Bambi"));
			System.out.println("Return value " + ret);
		}
	}
}
