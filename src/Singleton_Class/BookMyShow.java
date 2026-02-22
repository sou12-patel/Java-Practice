package Singleton_Class;

class Theater {
	private int Seats = 100;
	private static Theater t;
	
	private Theater() {}
	public void BookTicket(int request) {
		if(request<=Seats) {
			Seats -= request;
			System.out.println(request+" Ticket is booked");
		}
		else if(Seats!=0){
			int booked = Seats;
			int notBooked = request - Seats;
			Seats=0;
			System.out.println(booked+" Ticket are Booked");
			System.out.println(notBooked+" Not Booked");
		}
		else {
			System.out.println("Seats are not Available now.......");
		}
	}
	public static Theater get() {
		if(t==null) {
			t = new Theater();
			return t;
		}
		return t;
	}
}

public class BookMyShow {

	public static void main(String[] args) {
		Theater t1 = Theater.get();
		t1.BookTicket(100);
		
		Theater t2 = Theater.get();
		t2.BookTicket(100);
		Theater t3 = Theater.get();
		t3.BookTicket(10);

	}

}
