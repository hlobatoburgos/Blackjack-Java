package myBlackjack;

public class Card {

	private int value;
	private String sign;
	private String name;
	
	public Card(int value, String sign, String name){
		this.value = value;
		this.sign = sign;
		this.name = name;
	}
	
	
	public int getValue() {
		return value;
	}
	
	public String toString(){
		return this.name + " of " + this.sign;
	}
	
}
