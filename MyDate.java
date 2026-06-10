//Date: 06/10/26
//Programmer: Abdul Mirza
// HW4
package chapter11;

public class MyDate {
	protected int year;
	protected int month;
	protected int day;
	
	MyDate(int year, int month, int day) {
		this.year  = year;
		this.month = month;
		this.day   = day;
		System.out.println("MyDate constructor");
	}
	
	public int getYear() {
		return year;
	}
	
	public void setYear(int year) {
		this.year = year;
	}
	
	public int getMonth() {
		return month;
	}
	
	public void setMonth(int month) {
		this.month = month;
	}
	
	public int getDay() {
		return day;
	}
	
	public void setDay(int day) {
		this.day = day;
	}
	
	public String toString() {
		return month + "/" + day + "/" + year;
	}
}
