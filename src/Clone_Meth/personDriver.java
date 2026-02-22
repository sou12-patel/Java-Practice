package Clone_Meth;

class Address implements Cloneable {
	String city;
	String country;

	public Address(String city, String country) {
		this.city = city;
		this.country = country;
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	@Override
	public String toString() {
		return city + " " + country;
	}
}

class person implements Cloneable{
	String name;
	int age;
	Address address;

	public person(String name, int age, Address address) {
		this.name = name;
		this.age = age;
		this.address = address;
	}

	@Override
	public String toString() {
		return name + " " + age + " " + address;
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		
		//return super.clone(); // shallow clone 
		
		person p = (person) super.clone();
		p.address = (Address) address.clone();  // deep clone
		return p;
	}
}

public class personDriver {

	public static void main(String[] args) throws CloneNotSupportedException {
		person p1 = new person("yash",30,new Address("KGF","India"));
		person p2 = (person) p1.clone();
		p2.address.city = "Banglore";
		System.out.println(p1);
		System.out.println(p2);

	}

}
