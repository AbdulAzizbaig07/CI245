//Date: 06/10/26
//Programmer: Abdul Mirza
// HW4

package chapter11;

public class TestProgram {

	public static void main(String[] args) {
		
		System.out.println("Person object -----");
		Person person = new Person("John Doe", "123 Main St", "312-555-0100", "john@email.com");
		
		System.out.println("Student object -----");
		Student student = new Student("Jane Smith", "456 Oak Ave", "312-555-0200", "jane@email.com", Student.SOPHOMORE);
		
		System.out.println("Employee object -----");
		MyDate hireDate1 = new MyDate(2015, 8, 20);
		Employee employee = new Employee("Bob Johnson", "789 Elm St", "312-555-0300", "bob@email.com", "Room 101", 75000.00, hireDate1);
		
		System.out.println("Faculty object -----");
		MyDate hireDate2 = new MyDate(2010, 1, 15);
		Faculty faculty = new Faculty("Dr. Alice Brown", "321 Maple Dr", "312-555-0400", "alice@email.com", "Room 202", 95000.00, hireDate2, "MWF 10-11am", "Professor");
		
		System.out.println("Staff object -----");
		MyDate hireDate3 = new MyDate(2018, 3, 5);
		Staff staff = new Staff("Charlie Wilson", "654 Pine Rd", "312-555-0500", "charlie@email.com", "Room 305", 55000.00, hireDate3, "Department Coordinator");
		
		System.out.println();
		System.out.println(person.toString());
		System.out.println(student.toString());
		System.out.println(employee.toString());
		System.out.println(faculty.toString());
		System.out.println(staff.toString());
	}

}
