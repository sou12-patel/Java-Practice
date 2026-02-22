package Method_overriding;

class Phone {
	public void call() {
		System.out.println("Normal Call");
	}
}

class Smartphone extends Phone {
	@Override
	public void call() {
		System.out.println("Hd voice Call");
	}

	public void search() {
		System.out.println("Normal Searching - java");
	}
}

class FlipSmart extends Smartphone {
	@Override
	public void search() {
		System.out.println("Safe Searching - java");
	}
}

public class MobileDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Phone p = new Phone();
		p.call();
		Smartphone s = new Smartphone();
		s.call();
		s.search();
		FlipSmart f = new FlipSmart();
		f.call();
		f.search();

	}

}
