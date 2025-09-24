package commandla;
//command line arguments are inputs provided to the program at the time of execution through the command line (terminal).
//Command Line Arguments are parameters that you pass to your Java program when you run it from the terminal (or command line).
//These parameters are passed to the main method as a String array (String[] args).


public class Ad{
	
	    public static void main(String[] args) {
	        System.out.println("Number of arguments: " + args.length);

	        for (int i = 0; i < args.length; i++) {
	            System.out.println("Argument[" + i + "]: " + args[i]);
	        }
	    }
}
// Dynamic Input Without Code Changes
///Used in Automation and Scripting
//In real-world projects or scripts, programs are often triggered automatically (cron jobs, shell scripts, CI/CD).
//Command-line args let you control behavior dynamically./Instead of hardcoding values or using Scanner every time, we can pass inputs from the command line when running the program
// Easier for Testing.