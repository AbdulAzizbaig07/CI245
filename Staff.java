//Date: 06/10/26
//Programmer: Abdul Mirza
// HW4
package chapter11;

public class Staff extends Employee {
    protected String title;

    public Staff() {
        super();
        System.out.println("Staff default constructor");
    }

    public Staff(String name, String address, String phoneNumber, String email,
                 String office, double salary, MyDate dateHired, String title) {
        super(name, address, phoneNumber, email, office, salary, dateHired);
        this.title = title;
        System.out.println("Staff constructor");
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                "%n----------------------------%n" +
                "Class       : Staff%n" +
                "Staff Title : %s",
                title);
    }
}
