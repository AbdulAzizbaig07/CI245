//Date: 06/10/26
//Programmer: Abdul Mirza
// HW4
package chapter11;

public class Student extends Person {
	public static final String FRESHMAN  = "Freshman";
	public static final String SOPHOMORE = "Sophomore";
	public static final String JUNIOR    = "Junior";
	public static final String SENIOR    = "Senior";
	
	protected String status;
	
	Student(String name, String address, String phoneNumber, String email, String status) {
		super(name, address, phoneNumber, email);
		this.status = status;
		System.out.println("Student constructor");
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String toString() {
		return "Student: " + name;
	}
}
