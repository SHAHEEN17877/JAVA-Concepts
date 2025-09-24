package inheritance;
//he super keyword refers to the immediate parent class object.
//It is mainly used in inheritance to access members (variables, methods, constructors) of the parent class.


	class Parent {
	    int num = 100;
	}

	class Child extends Parent {
	    int num = 200;

	    void show() {
	        System.out.println("Child num: " + num);
	        System.out.println("Parent num: " + super.num);
	    }
	}
	public class Superkeyword {
	    public static void main(String[] args) {
	        Child c = new Child();
	        c.show();
	    }
	}


