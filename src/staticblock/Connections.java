package staticblock;
import java.sql.*;
//anonymous connection class
//It usually refers to using an Anonymous Inner Class for creating an object that connects to something (like a database or an event listener), without defining a separate implementation class.

//So instead of writing a full class that implements an interface (e.g., ActionListener, Runnable, or JDBC interface), we directly use an anonymous inner class.
public class Connections {

	    public static void main(String[] args) throws Exception {
	        // Registering a driver using anonymous inner class
	        Driver myDriver = new Driver() {
	            @Override
	            public Connection connect(String url, java.util.Properties info) {
	                System.out.println("Custom connection established to: " + url);
	                return null; // Just demo, normally return a real connection
	            }

	            @Override
	            public boolean acceptsURL(String url) { return true; }
	            @Override
	            public DriverPropertyInfo[] getPropertyInfo(String url, java.util.Properties info) { return null; }
	            @Override
	            public int getMajorVersion() { return 1; }
	            @Override
	            public int getMinorVersion() { return 0; }
	            @Override
	            public boolean jdbcCompliant() { return false; }
	            @Override
	            public java.util.logging.Logger getParentLogger() { return null; }
	        };

	        // Use anonymous driver
	        myDriver.connect("jdbc:customdb://localhost:3306/test", null);
	    }
	}
