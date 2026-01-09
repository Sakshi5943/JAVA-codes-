package kse_package;

public class Encapsulation {
	
	private int rollno;
	private String name;
	private String college;
	
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {   
		this.name = name;
	}
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	

 
class Test{

	public static void main(String[] args) {
		Encapsulation a= new Encapsulation();
		
		a.setRollno(100);
		System.out.println(a.getRollno());
		a.setName("sakshi");
		System.out.println(a.getName());
		a.setCollege("kse");
		System.out.println(a.getCollege());
	}
  }
}

