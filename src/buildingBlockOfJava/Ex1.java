package buildingBlockOfJava;



public class Ex1 {
    int number = 10;  // variable

    void display() {  // method
        System.out.println("Number is: " + number);
    }

    public static void main(String[] args) {  // main method
        Ex1 obj = new Ex1();    // object
        obj.display();                        // method call
    }
}

