package packagess;
//It is used to group related classes, interfaces, and sub-packages together.
public class Ex {

	    public void display() {
	        System.out.println("Hello from MyClass inside mypack package!");
	        Ex e=new Ex();
	        
	    }
	
}
//used for reusablility purpose
//there are 2 types of packages built in ND USER DEFINED
//BUILT IN-java.util.in,java.util.*;
//user defined-package sha



//A subpackage is a package that exists inside another package.
//java.util → a package.

//java.util.regex → a subpackage of util.


//java.lang is the default package in Java.
//Automatically imported in every Java program → you don’t need import java.lang.*;
//That’s why you can use String, Object, Math, etc., directly without importing.
//Provides methods like toString(), equals(), hashCode(), clone(), etc.


//Built-in Classes in Java
//They provide ready-made functionality so you don’t need to write everything from scratch.
//Examples: String, Scanner, ArrayList, Math, File, etc.