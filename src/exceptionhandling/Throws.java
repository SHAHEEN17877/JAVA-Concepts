package exceptionhandling;
//throws is used in a method declaration to specify the exceptions that a method might throw.

//It tells the caller of the method:

//"Hey, I might throw this exception. You must handle it (try-catch) or declare it further."
class Test {
    // Method declares that it may throw IOException
    void readFile() throws java.io.IOException {
        throw new java.io.IOException("File not found!");
    }
}

public class Throws {
    public static void main(String[] args) {
        Test t = new Test();
        try {
            t.readFile();
        } catch (java.io.IOException e) {
            System.out.println("Caught: " + e);
        }
    }
}

