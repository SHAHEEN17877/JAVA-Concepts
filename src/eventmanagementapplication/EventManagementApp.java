package eventmanagementapplication;

public class EventManagementApp {

	
	    public static void main(String[] args) {
	        Event e1 = new WeddingEvent("Wedding Ceremony", "10-Sep-2025", "Mumbai", "Shaheen & Ayesha");
	        Event e2 = new CorporateEvent("Tech Conference", "15-Oct-2025", "Bangalore", "IBM");
	        Event e3 = new BirthdayEvent("Birthday Party", "1-Dec-2025", "Delhi", "Rahul");

	        e1.displayDetails();
	        System.out.println("-----");
	        e2.displayDetails();
	        System.out.println("-----");
	        e3.displayDetails();
	    }
	}


