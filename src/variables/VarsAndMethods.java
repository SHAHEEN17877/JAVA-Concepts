package variables;

//public class VarsAndMethods {
//
//	class Parent {
//	    String name = "Parent";
//
//	    void show() {
//	        System.out.println("Parent method, name = " + name);
//	    }
//	}
//
//	class Child extends Parent {
//	    String name = "Child";
//
//	    @Override
//	    void show() {
//	        System.out.println("Child method, name = " + name);
//	    }
//	}
//
//	public class Main {
//	    public static void main(String[] args) {
//	        Parent p = new Child();
//	        System.out.println(p.name); // Parent (variable hiding)
//	        p.show();                   // Child method, name = Child (method overriding)
//
//	        Child c = new Child();
//	        System.out.println(c.name); // Child
//	        c.show();                   // Child method, name = Child
//	    }
//	}
//Variables → decided at compile time (reference type).
//
//Methods → decided at runtime (object type).
//| Feature            | Variables                     | Methods               |
//| ------------------ | ----------------------------- | --------------------- |
//| Can be overridden? | ❌ No (only hidden)            | ✅ Yes                 |
//| Decided at         | Compile time (reference type) | Runtime (object type) |
//| Polymorphism?      | ❌ No                          | ✅ Yes                 |
