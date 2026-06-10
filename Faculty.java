//Date: 06/10/26
//Programmer: Abdul Mirza
// HW4
package chapter11;

public class Faculty extends Employee {
    protected String officeHours;
    protected String rank;

    public Faculty() {
        super();
        System.out.println("Faculty default constructor");
    }

    public Faculty(String name, String address, String phoneNumber, String email,
                   String office, double salary, MyDate dateHired,
                   String officeHours, String rank) {
        super(name, address, phoneNumber, email, office, salary, dateHired);
        this.officeHours = officeHours;
        this.rank = rank;
        System.out.println("Faculty constructor");
    }

    public String getOfficeHours() {
        return officeHours;
    }

    public void setOfficeHours(String officeHours) {
        this.officeHours = officeHours;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                "%n----------------------------%n" +
                "Class                : Faculty%n" +
                "Faculty Office Hours : %s%n" +
                "Faculty Rank         : %s",
                officeHours, rank);
    }
}
