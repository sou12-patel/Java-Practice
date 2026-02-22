package Object_Class_Methods;

public class To_String {
	int i;
	int j;
	public To_String(int i,int j) {
		this.i = i;
		this.j = j;
	}
	@Override
	public String toString() {
		return i+" "+j;
		}

	public static void main(String[] args) {
		To_String t = new To_String(10,20);
		System.out.println(t);
		
		To_String t1 = new To_String(30,40);
		System.out.println(t1.toString());

	}

}
