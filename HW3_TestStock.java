package chapter9;

public class HW3_TestStock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stock myStock = new Stock("ORCL","Oracle Corporation");
		
		myStock.setPreviousClosingPrice(34.5);
		myStock.setCurrentPrice(34.5);
		System.out.println(myStock);
		
		Stock yourStock= new Stock("AAPL","Apple Inc");
		yourStock.setPreviousClosingPrice(259);
		yourStock.setCurrentPrice(302);
		System.out.println(yourStock);
				
	}

}
