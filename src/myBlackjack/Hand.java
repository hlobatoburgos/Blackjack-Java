package myBlackjack;

import java.util.ArrayList;

public class Hand {
	private ArrayList<Card> myCards;
	
	public Hand() {
		myCards = new ArrayList<>();
	}
	
	public void addCard(Card c) {
		myCards.add(c);
	}
	
	public int getScore() {
		int score = 0;
		for(Card card : myCards)
		{
			score += card.getValue();
		}
		int aces = numOfAces();
	    while (score > 21 && aces > 0) {
	        score -= 10;
	        aces--;
	    }
		return score;
	}
	
	public ArrayList<Card> getCards() {
        return this.myCards;
    }
	
	public void showHand() {
		System.out.println("Cards: ");
		for(Card card : myCards)
		{
			System.out.println(card.toString());
		}
	}
	public void showCard() {
		
	}
	public int numOfAces() {
    	int counter = 0;
    	
    	for(Card card : myCards) {
    		if(card.getValue() == 11) {
    			counter++;
    		}
    	}
    	return counter;
    }
	public void resetHand()
	{
		this.myCards.clear();
	}
	
}	
