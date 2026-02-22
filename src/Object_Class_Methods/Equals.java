package Object_Class_Methods;


public class Equals {
	int i;
	int j;
	public Equals(int i,int j) {
		this.i=i;
		this.j=j;
	}
	@Override
	public boolean equals(Object o) {
		Equals e = (Equals) o;
		return this.i==e.i&& this.j==e.j;
	}

	public static void main(String[] args) {
		Equals e1 = new Equals(10,20);
		Equals e2 = new Equals(10,20);
		System.out.println(e1==e2);
		System.out.println(e1.equals(e2));
	}

}
