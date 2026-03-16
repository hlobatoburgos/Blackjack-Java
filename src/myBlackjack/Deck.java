package myBlackjack;

import java.util.Collections;
import java.util.ArrayList;


public class Deck {

	private ArrayList<Card> cards;
	
	public Deck(){
		
		cards = new ArrayList<>();
		String[] names = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "Jester", "Queen", "King"};
		String[] signs = {"Hearts", "Diamonds", "Clubs", "Spades"};
		
		for(String name : names)
		{
			
			for(String sign : signs)
			{
				int value;
				if(name.equals("Ace")) {
					value = 11;
				}
				else if(name.equals("Jester")|| name.equals("Queen") || name.equals("King")) {
					value = 10;
				}
				else {
					value = Integer.parseInt(name);
				}
				cards.add(new Card(value, sign, name));
			}
		}
	}
	
	public void Shuffle() {
		if(cards.isEmpty())
		{
			System.out.println("Deck is Empty :(");
		}
		else {
			Collections.shuffle(cards);
			System.out.println("Deck Shuffled!");
		}
	}
	public Card Draw() {
		if(cards.size() == 0)
		{
			System.out.println("|| DECK IS EMPTY ||");
		}
		return cards.remove(0);
	}
}
