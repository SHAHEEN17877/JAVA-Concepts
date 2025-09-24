//package thread;
//
//public class GcMethod {
//
//	In Java, objects are created in heap memory using new.
//
//	When an object is no longer referenced, it becomes unreachable.
//
//	The Garbage Collector (GC) is responsible for automatically reclaiming memory occupied by such unused objects.
//
//	👉 In short:
//	Garbage Collection frees memory by destroying unreachable objects automatically.
//
//	🔹 Why Garbage Collection?
//
//	Prevents memory leaks (unused objects filling memory).
//
//	Saves programmers from manually freeing memory (like in C/C++ free() or delete).
//
//	Makes Java a memory-safe language.
//
//	🔹 How it Works
//
//	The JVM has a Garbage Collector thread that runs in the background.
//
//	It checks for objects that are no longer reachable.
//
//	These unreachable objects are removed, and memory is freed.
//
//	🔹 Ways Objects Become Eligible for GC
//
//	Nullifying reference
//
//	String s = new String("Hello");
//	s = null; // "Hello" is now eligible for GC
//
//
//	Reassigning reference
//
//	String s1 = new String("A");
//	String s2 = new String("B");
//	s1 = s2; // "A" object is eligible for GC
//
//
//	Objects created inside method
//
//	void show() {
//	    String msg = new String("Hi");
//	    // msg becomes eligible for GC after method ends
//	}
//
//
//	Anonymous objects
//
//	new String("Temp"); // immediately eligible for GC
//
//	🔹 Requesting Garbage Collection
//
//	You cannot force GC, but you can request it:
//
//	System.gc(); 
//	// OR
//	Runtime.getRuntime().gc();
//
//
//	⚠️ JVM decides whether to run GC or not.
//
//	🔹 finalize() method (deprecated in Java 9+)
//
//	Before destroying an object, GC used to call finalize() once.
//	Example:
//
//	@Override
//	protected void finalize() throws Throwable {
//	    System.out.println("Object is garbage collected!");
//	}
//
//
//	👉 But now, finalize() is deprecated. Instead, we use try-with-resources or Cleaner.
//
//	🔹 Types of Garbage Collectors in JVM
//
//	Serial GC → Simple, single-threaded, best for small apps.
//
//	Parallel GC → Uses multiple threads, good for medium apps.
//
//	G1 GC (Garbage First) → Splits heap into regions, fast collection, default in newer JVMs.
//
//	ZGC & Shenandoah → Very low pause times, used in large-scale apps.
//
//	✅ Summary:
//	Garbage Collection in Java is an automatic memory management process where JVM removes unused objects to free up heap space. It reduces programmer effort and prevents memory leaks.
