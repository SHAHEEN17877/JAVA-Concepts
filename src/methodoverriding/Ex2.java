package methodoverriding;
//So yes, overriding requires inheritance.
//That means you must either:
//
//extend another class OR
//
//implement an interface (because interface methods are overridden too).


	class Employee {
	    double getSalary() {
	        return 20000;
	    }
	}

	class Manager extends Employee {
	    double getSalary() {
	        return 50000;
	    }
	}
	public class Ex2 {
	    public static void main(String[] args) {
	        Employee e = new Manager();
	        System.out.println("Salary: " + e.getSalary()); // 50000
	    }
	}

