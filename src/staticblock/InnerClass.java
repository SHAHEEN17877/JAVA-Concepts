//package staticblock;
////An inner class is a class defined inside another class.
////They help logically group classes and provide better encapsulation and readability.
//public class InnerClass {
//
//	Non-static Inner Class (Member Inner Class)
//
//	Defined inside another class without static.
//
//	Can access all members of the outer class (even private).
//
//	Needs an instance of the outer class.
//
//	class Outer {
//	    private String msg = "Hello!";
//	    class Inner {
//	        void show() {
//	            System.out.println(msg); // Accessing outer member
//	        }
//	    }
//	}
//	public class Main {
//	    public static void main(String[] args) {
//	        Outer outer = new Outer();
//	        Outer.Inner inner = outer.new Inner();
//	        inner.show();
//	    }
//	}
//
//
//	Static Nested Class
//
//	Declared with the static keyword.
//
//	Cannot access non-static members of outer class directly.
//
//	Does not require an outer class object.
//
//	class Outer {
//	    static class Inner {
//	        void show() {
//	            System.out.println("Static Inner Class");
//	        }
//	    }
//	}
//	public class Main {
//	    public static void main(String[] args) {
//	        Outer.Inner inner = new Outer.Inner(); // No outer object needed
//	        inner.show();
//	    }
//	}
//
//
//	Local Inner Class
//
//	Declared inside a method, constructor, or block.
//
//	Scope is limited to that block.
//
//	Can access final/effectively final local variables.
//
//	class Outer {
//	    void display() {
//	        class LocalInner {
//	            void msg() {
//	                System.out.println("Local Inner Class inside method");
//	            }
//	        }
//	        LocalInner inner = new LocalInner();
//	        inner.msg();
//	    }
//	}
//	public class Main {
//	    public static void main(String[] args) {
//	        new Outer().display();
//	    }
//	}
//
//
//	Anonymous Inner Class
//
//	Class without a name, declared and instantiated in a single expression.
//
//	Often used to override a method or implement an interface quickly.
//
//	interface Greeting {
//	    void sayHello();
//	}
//	public class Main {
//	    public static void main(String[] args) {
//	        Greeting g = new Greeting() {
//	            @Override
//	            public void sayHello() {
//	                System.out.println("Hello from Anonymous Class");
//	            }
//	        };
//	        g.sayHello();
//	    }
//	}
//
//	🔹 Advantages of Inner Classes
//
//	Logical grouping of classes.
//
//	Better encapsulation (can access private members).
//
//	Cleaner and more readable code.
//
//	Useful for event handling and multithreading.
//
//	✅ In short:
//
//	Member Inner Class → needs outer object.
//
//	Static Nested Class → no outer object needed.
//
//	Local Inner Class → inside method/block.
//
//	Anonymous Inner Class → no name, used once (inline).
