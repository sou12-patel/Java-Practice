package Method_overriding;

class Bank{
	int rateofInt() {
		return 0;
	}
}
class SBI extends Bank{
	@Override
	int rateofInt() {
		return 11;
	}
}
class ICICI extends Bank{
	@Override
	int rateofInt() {
		return 12;
	}
}
class Axis extends Bank{
	@Override
	int rateofInt() {
		return 10;
	}
}

public class BankDriver {

	public static void main(String[] args) {
		Bank b = new Bank();
		SBI s = new SBI();
		ICICI i = new ICICI();
		Axis a = new Axis();
		
		System.out.println("Bank rate of interest is : "+b.rateofInt());
		System.out.println("SBI rate of Interest is : "+s.rateofInt());
		System.out.println("ICICI rate of interest is : "+i.rateofInt());
		System.out.println("Axis rate of Interest is : " +a.rateofInt());

	}

}
