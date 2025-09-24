package eventmanagementapplication;



	class CorporateEvent extends Event {
	    String companyName;

	    CorporateEvent(String name, String date, String location, String companyName) {
	        super(name, date, location);
	        this.companyName = companyName;
	    }

	    @Override
	    void displayDetails() {
	        super.displayDetails();
	        System.out.println("Company: " + companyName);
	    }
	}

