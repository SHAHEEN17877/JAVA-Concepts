package strings;
//InputStream / OutputStream work with bytes → best for images, videos, PDFs.
//
//Reader / Writer work with characters (Unicode) → best for text files.
//
//Located in java.io package.
//
//🔹 Common Classes
//
//FileReader → read characters from a file.
//
//FileWriter → write characters to a file.
//
//BufferedReader / BufferedWriter → read/write efficiently (line by line).
import java.io.*;
public class ReaderndWriter {

	

	    public static void main(String[] args) {
	        try {
	            FileReader fr = new FileReader("input.txt");     // reading file
	            FileWriter fw = new FileWriter("output.txt");    // writing file

	            int ch;
	            while ((ch = fr.read()) != -1) {   // read char by char
	                fw.write(ch);                  // write to output file
	            }

	            fr.close();
	            fw.close();
	            System.out.println("File copied successfully using Reader & Writer!");
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}


