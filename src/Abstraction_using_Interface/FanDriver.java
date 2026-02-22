package Abstraction_using_Interface;

interface Switch{
	void On();
	void Off();
}
interface Regulator{
	void increaseSpeed();
	void decreaseSpeed();
}
class Fan implements Switch,Regulator{
	@Override
	public void increaseSpeed() {
		System.out.println("Speed Increase");
	}
	@Override
	public void decreaseSpeed() {
		System.out.println("Speed Dicrease");
	}
	@Override
	public void On() {
		System.out.println("Fan On");
	}
	@Override
	public void Off() {
		System.out.println("Fan Off");
		}
	}

public class FanDriver {

	public static void main(String[] args) {
		Regulator r = new Fan();
		r.increaseSpeed();
		r.decreaseSpeed();
	System.out.println("-------------------------");
		Switch s = new Fan();
		s.On();
		s.Off();
	System.out.println("---------------------------");
	   Fan f = (Fan)r;
	   f.On();
	   f.decreaseSpeed();
	   f.increaseSpeed();
	   f.Off();
		

	}

}
