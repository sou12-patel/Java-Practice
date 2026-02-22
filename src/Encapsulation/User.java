package Encapsulation;

import java.util.Scanner;

class Facebook{
	private String Id;
	private String pass;
	
	public String getId() {
		return Id;
	}
	public void setId(String Id) {
		this.Id = Id;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	
}

public class User extends Facebook {

	public static void main(String[] args) {
		System.out.println("Enter the user Details");
		Scanner sc = new Scanner(System.in); 
		String id = sc.nextLine();
		String pass = sc.nextLine();
		
		User u = new User();
		System.out.println(u.getId());
		System.out.println(u.getPass());
		System.out.println("-------------------------");
		u.setId(id);
		u.setPass(pass);
		
		System.out.println("User Id is : "+u.getId());
		System.out.println("User Pass is : "+u.getPass());
		
		

	}

}
