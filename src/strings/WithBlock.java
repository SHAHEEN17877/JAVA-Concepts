package strings;
import java.io.*;
import java.util.StringTokenizer;
public class WithBlock {

	    public static void main(String[] args) {
	        int wordCount = 0;

	        // Try-with-resources block (auto closes BufferedReader)
	        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
	            String line;

	            // Read file line by line
	            while ((line = br.readLine()) != null) {
	                // Tokenize line
	                StringTokenizer st = new StringTokenizer(line);
	                wordCount += st.countTokens();
	            }

	            System.out.println("Total number of words: " + wordCount);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}

