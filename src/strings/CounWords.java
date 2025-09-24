package strings;
import java.io.*;
import java.util.StringTokenizer;

public class CounWords {

	    public static void main(String[] args) {
	        int wordCount = 0;

	        try {
	            // Open file using BufferedReader
	            BufferedReader br = new BufferedReader(new FileReader("input.txt"));
	            String line;

	            // Read file line by line
	            while ((line = br.readLine()) != null) {
	                // Tokenize each line
	                StringTokenizer st = new StringTokenizer(line);

	                // Count tokens (words) in each line
	                wordCount += st.countTokens();
	            }

	            br.close(); // Close reader
	            System.out.println("Total number of words: " + wordCount);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}


