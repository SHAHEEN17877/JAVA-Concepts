package encapsulation;
//Encapsulation = Binding data (variables) and methods (getters/setters) into a single unit (class).
//
//In Java, an Encapsulated Class is a class where:
//
//Instance variables are declared private (hidden from outside).
//
//Access is provided through public getters and setters.
//
//The class protects data and provides controlled access.


//class Student {
//    // Step 1: Private variables
//    private String name;
//    private int age;
//
//    // Step 2: Public getter and setter methods
//    public String getName() {
//        return name;
//    }
//    public void setName(String name) {
//        if(name != null && !name.isEmpty()) {
//            this.name = name;
//        } else {
//            System.out.println("Invalid name!");
//        }
//    }
//
//    public int getAge() {
//        return age;
//    }
//    public void setAge(int age) {
//        if(age > 0) {
//            this.age = age;
//        } else {
//            System.out.println("Age must be positive!");
//        }
//    }
//}
//


//Data hiding – Outside classes can’t access fields directly.
//
//Controlled access – Through validation inside setters.
//
//Flexibility – Internal implementation can change without affecting outside code.
//
//Security – Sensitive data stays protected.
//
//✅ In short:
//An Encapsulated Class = private fields + public getters/setters → ensures data hiding and controlled access.
