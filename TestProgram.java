//Date: 06/10/26
//Programmer: Abdul Mirza
// HW4
package chapter11;

public class TestProgram {
    private static final String LINE = "----------------------------------------";

    public static void main(String[] args) {
        System.out.println("--Create and display a person--");
        Person person = new Person(
                "Smith",
                "813 Broadway",
                "312 939-0111",
                "smith@eastwest.edu");
        System.out.println(person);
        System.out.println(LINE);

        System.out.println("\n--Create and display an employee--");
        Employee employee1 = new Employee();
        System.out.println(employee1);
        System.out.println(LINE);

        Employee employee2 = new Employee(
                "Jane",
                "111 Main ST",
                "773-111-222",
                "smith@eastwest.edu",
                "Room 101",
                75000.0,
                new MyDate(2015, 8, 20));
        System.out.println(employee2);
        System.out.println(LINE);

        System.out.println("\n--Create and display a student--");
        Student student = new Student(
                "John",
                "456 Oak Ave",
                "312-555-0200",
                "john@eastwest.edu",
                Student.SOPHOMORE);
        System.out.println(student);
        System.out.println(LINE);

        System.out.println("\n--Create and display a faculty member--");
        Faculty faculty = new Faculty(
                "Dr. Alice Brown",
                "321 Maple Dr",
                "312-555-0400",
                "alice@eastwest.edu",
                "Room 202",
                95000.0,
                new MyDate(2010, 1, 15),
                "MWF 10-11 AM",
                "Professor");
        System.out.println(faculty);
        System.out.println(LINE);

        System.out.println("\n--Create and display a staff member--");
        Staff staff = new Staff(
                "Charlie Wilson",
                "654 Pine Rd",
                "312-555-0500",
                "charlie@eastwest.edu",
                "Room 305",
                55000.0,
                new MyDate(2018, 3, 5),
                "Department Coordinator");
        System.out.println(staff);
        System.out.println(LINE);
    }
}

