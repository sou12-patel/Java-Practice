package Method_overriding;

class Whats_1{
	Whats_1 sent() {
		System.out.println("Single-Tick");
		return new Whats_1();
	}
}
class Whats_2 extends Whats_1{
	@Override
	protected Whats_1 sent() {
		super.sent();
		System.out.println("Double - Tick");
		return new Whats_1();
	}
	public void voiceMsg() {
		System.out.println("Voice note");
	}
	public void videoCall() {
		System.out.println("Noral Voice Call");
	}
}

class Whats_3 extends Whats_2{
	@Override
	public Whats_2 sent() {
		super.sent();
		System.out.println("Blue-Tick");
		return new Whats_2();
	}
	
	@Override
	public void videoCall() {
		super.videoCall();
		System.out.println("Filters-videocall");
	}
}


public class WhatsAppDriver {

	public static void main(String[] args) {
		Whats_3 w3 = new Whats_3();
		w3.sent();
		w3.voiceMsg();
		w3.videoCall();

	}

}
