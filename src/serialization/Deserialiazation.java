//package serialization;
////Deserialization is the process of converting data from a stored or transferred format (like JSON, XML, or binary) back into a usable object in a programming language.
////It’s the opposite of serialization (where you convert an object into a transferable format).
//import com.fasterxml.jackson.databind.ObjectMapper;
//public class Deserialiazation {
//
//	
//
//	class User {
//	    public int id;
//	    public String name;
//	    public String email;
//	}
//
//	public class DeserializationExample {
//	    public static void main(String[] args) {
//	        try {
//	            String json = "{\"id\":1,\"name\":\"Shaheen\",\"email\":\"shaheen@example.com\"}";
//
//	            ObjectMapper mapper = new ObjectMapper();
//	            
//	            // Deserialization: JSON -> Java Object
//	            User user = mapper.readValue(json, User.class);
//
//	            System.out.println("ID: " + user.id);
//	            System.out.println("Name: " + user.name);
//	            System.out.println("Email: " + user.email);
//
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	        }
//	    }
//	
