package strings;
import java.io.*;
//I/O = Input / Output.
//
//In Java, Streams are used to read and write data (flow of data).
//
//A stream is a sequence of data → like a pipeline that connects a data source to a program (input) or program to a destination (output).
//
//Located in java.io package.
//
//🔹 Types of Streams
//
//Streams in Java are mainly divided into two categories:
//
//1. Byte Streams
//
//Used to handle binary data (images, audio, video, .exe files, etc.).
//
//Classes:
//
//InputStream (abstract class for reading bytes)
//
//OutputStream (abstract class for writing bytes)
//
//Example subclasses: FileInputStream, FileOutputStream, BufferedInputStream, BufferedOutputStream.
public class IOStreams {


	    public static void main(String[] args) throws Exception {
	        FileInputStream fin = new FileInputStream("input.txt");
	        FileOutputStream fout = new FileOutputStream("output.txt");

	        int i;
	        while ((i = fin.read()) != -1) {
	            fout.write(i); // copying file
	        }
	        fin.close();
	        fout.close();
	        System.out.println("File copied using Byte Stream!");
	    }
	}

