package eventmanagementapplication;


	class BirthdayEvent extends Event {
	    String birthdayPerson;

	    BirthdayEvent(String name, String date, String location, String birthdayPerson) {
	        super(name, date, location);
	        this.birthdayPerson = birthdayPerson;
	    }

	    @Override
	    void displayDetails() {
	        super.displayDetails();
	        System.out.println("Birthday Person: " + birthdayPerson);
	    }
	}


