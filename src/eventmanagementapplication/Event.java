package eventmanagementapplication;


	class Event {
	    String name;
	    String date;
	    String location;

	    Event(String name, String date, String location) {
	        this.name = name;
	        this.date = date;
	        this.location = location;
	    }

	    void displayDetails() {
	        System.out.println("Event: " + name);
	        System.out.println("Date: " + date);
	        System.out.println("Location: " + location);
	    }
	}


