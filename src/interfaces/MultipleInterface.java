package interfaces;

//We use multiple interfaces in Java because they solve a big limitation: Java doesn’t allow multiple inheritance of classes. Interfaces give us the flexibility of multiple inheritance without the diamond problem.
	interface A {
	    void methodA();
	}

	interface B {
	    void methodB();
	}

	class MyClass1 implements A, B {
	    public void methodA() {
	        System.out.println("Method A implemented");
	    }

	    public void methodB() {
	        System.out.println("Method B implemented");
	    }
	}
	public class MultipleInterface {

	    public static void main(String[] args) {
	        MyClass1 obj = new MyClass1();
	        obj.methodA();
	        obj.methodB();
	    }
	}


