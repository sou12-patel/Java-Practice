package Clone_Meth;

class Address1{
	String city;
	String country;
	public Address1 (String city,String country) {
		this.city = city;
		this.country = country;
	}
	@Override
	public String toString() {
		return city+" "+country;
	}
	
	Address1(Address1 a) {
        this.city = a.city;
        this.country = a.country;
    }
}
class Person1{
	String name;
	int age;
	Address1 address;
	public Person1(String name,int age,Address1 address) {
		this.name = name;
		this.age = age;
		this.address = address;
	}
	
	Person1(Person1 p) {
        this.name = p.name;
        this.age = p.age;
        //this.address = p.address; // shallow cloning using constructor
        this.address = new Address1(p.address);// deep cloning using constructor
	}
	@Override
	public String toString() {
		return name+" "+age+" "+address;
	}
}

public class personDrive1 {

	public static void main(String[] args) {
		Person1 p1 = new Person1("Sk",20,new Address1("Sagar","India"));
		Person1 p2 = new Person1(p1);
		p2.address.city = "Banglore";
		System.out.println(p1);
		System.out.println(p2);

	}

}
