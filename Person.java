//Date: 06/10/26
//Programmer: Abdul Mirza
// HW4
package chapter11;

public class Person {
    protected String name;
    protected String address;
    protected String phoneNumber;
    protected String email;

    public Person() {
        System.out.println("Person constructor - no argument");
    }

    public Person(String name, String address, String phoneNumber, String email) {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        System.out.println("Person constructor - with specific value");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format(
                "Class   : Person%n" +
                "Name    : %s%n" +
                "Address : %s%n" +
                "Phone   : %s%n" +
                "Email   : %s",
                name, address, phoneNumber, email);
    }
}
