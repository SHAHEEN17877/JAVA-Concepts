package serialization;
//Serialization is the process of converting an object into a byte stream so that it can be:
//
//Stored in a file
//
//Sent over a network
//
//Saved in a database
//
//Deserialization is the reverse → converting byte stream back into the original object.
//
//🔹 Why use Serialization?
//
//Save object state permanently (e.g., saving game progress).
//
//Transfer objects across network (e.g., in distributed applications).
//
//Deep cloning of objects.
//
//🔹 How to Enable Serialization
//
//A class must implement the Serializable interface (marker interface, no methods).
import java.io.*;




	// Class must implement Serializable
	class Student implements Serializable {
	    int id;
	    String name;

	    Student(int id, String name) {
	        this.id = id;
	        this.name = name;
	    }
	}

	public class Ex1 {
	    public static void main(String[] args) {
	        // Serialization
	        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
	            Student s1 = new Student(101, "Shaheen");
	            out.writeObject(s1);
	            System.out.println("Object has been serialized!");
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        // Deserialization
	        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.ser"))) {
	            Student s2 = (Student) in.readObject();
	            System.out.println("Object has been deserialized!");
	            System.out.println("ID: " + s2.id + ", Name: " + s2.name);
	        } catch (IOException | ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	    }
	}


