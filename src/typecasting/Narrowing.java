package typecasting;

//Narrowing Casting (Manual)	Larger → Smaller data type (double → int)


public class Narrowing {

    public static void main(String[] args) {
        double x = 9.78;
        int y = (int) x; // double to int (manual narrowing)

        System.out.println("Narrowing: " + y); // Output: 9
    }
}
