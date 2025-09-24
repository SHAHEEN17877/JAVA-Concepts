package strings;

public class StringHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = " Java Programming ";

		// Length
		System.out.println(str.length());     // 17

		// Char at index
		System.out.println(str.charAt(2));    // v

		// Substring
		System.out.println(str.substring(5));       // "Programming"
		System.out.println(str.substring(0, 4));    // "Java"

		// Concatenation
		System.out.println(str.concat(" Language")); // " Java Programming  Language"

		// Equals
		System.out.println(str.equals("Java"));      // false
		System.out.println(str.equalsIgnoreCase("java programming")); // true

		// Contains
		System.out.println(str.contains("Java"));    // true

		// Replace
		System.out.println(str.replace("Java", "C++")); // " C++ Programming "

		// Trim (remove spaces)
		System.out.println(str.trim());             // "Java Programming"

		// Upper & Lower
		System.out.println(str.toUpperCase());      // " JAVA PROGRAMMING "
		System.out.println(str.toLowerCase());      // " java programming "

	}

}
