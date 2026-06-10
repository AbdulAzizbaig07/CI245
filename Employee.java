package chapter11;

public class Employee extends Person {
    protected String office;
    protected double salary;
    protected MyDate dateHired;

    public Employee() {
        super();
        System.out.println("Employee default constructor");
    }

    public Employee(String name, String address, String phoneNumber, String email,
                    String office, double salary, MyDate dateHired) {
        super(name, address, phoneNumber, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
        System.out.println("Employee constructor");
    }

    public String getOffice() {
        return office;
    }

    public void setOffice(String office) {
        this.office = office;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public MyDate getDateHired() {
        return dateHired;
    }

    public void setDateHired(MyDate dateHired) {
        this.dateHired = dateHired;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                "%n----------------------------%n" +
                "Class              : Employee%n" +
                "Employee Salary    : %.1f%n" +
                "Employee Office    : %s%n" +
                "Employee HireDate  : %s",
                salary, office, dateHired);
    }
}
