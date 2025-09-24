package eventmanagementapplication;


	class WeddingEvent extends Event {
	    String coupleNames;

	    WeddingEvent(String name, String date, String location, String coupleNames) {
	        super(name, date, location);  // Call parent constructor
	        this.coupleNames = coupleNames;
	    }

	    @Override
	    void displayDetails() {
	        super.displayDetails();
	        System.out.println("Couple: " + coupleNames);
	    }
	}



