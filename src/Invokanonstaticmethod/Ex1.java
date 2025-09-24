package Invokanonstaticmethod;
//Invoking a non static method
//non-static methods belong to an object, not the class.
//So, to invoke a non-static method, you need an object reference.

class Demo {
    void display() {
        System.out.println("This is a non-static method");
    }

    public static void main(String[] args) {
        // main() is static, so create an object to call display()
        Demo obj = new Demo();
        obj.display();  // ✅ Invoking non-static method
    }
}
//Static members belong to the class, stored in method area, and exist even without any object.

//Non-static members belong to objects, stored in heap memory, and exist only after an object is created.
