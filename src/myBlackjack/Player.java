package myBlackjack;

public class Player {

	private int cash;
	private Hand hand;
	
	
	public Player() {
		cash = 0;
		this.hand = new Hand();
		
	}
	
	public void addCash(int c) {
		cash += c;
	}
	public int getCash() {
		return this.cash;
	}
	public Hand getHand() {
		return this.hand;
	}
}
