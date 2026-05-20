package chapter9;

public class Stock {
	private String symbol;
	private String name;
	private double previousClosingPrice;
	private double currentPrice;
	
	//Method
	public Stock (String newSymbol, String newName) {
		symbol= newSymbol;
		name = newName;
		
		
	}

	
	//accessor methods
	public String getSymbol() {
		return symbol;
	}
	
	public String getName() {
		return name;
	
	}
	
	public double getPreviousClosingPrice() {
		return previousClosingPrice;
	}
	
	public double getCurrentPrice() {
		return currentPrice;
	}
	
	
	
	public void setPreviousClosingPrice (double newprice) {
		
		previousClosingPrice=newprice;
	}
	
	public void setCurrentPrice (double newprice) {
		
		currentPrice=newprice;
	}
	
	public double getChangePercent () {
		
		return(currentPrice-previousClosingPrice)/previousClosingPrice;
	}
	
	public String toString() {
		return "The object:\n"+"\nCompany Name:    "+name +
				"\nStock Symbol:   "+ symbol+
				"\n Current Price: $"+currentPrice+
				"\n Percentage Change:  "+ ((int)(getChangePercent()*10000) )/100.0+"%";
	}
	
}
