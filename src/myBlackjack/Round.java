package myBlackjack;

import java.util.Scanner;

public class Round {
    public static final String RESET = "\u001B[0m";
    public static final String YELLOW = "\u001B[33m";
	
	private Deck deck;
	public Player user;
	private Scanner scanner;
	public Player dealer;
	private int bet = 0;
	
	public Round(Scanner scanner, Player user, Player dealer) {
		this.deck = new Deck();
		this.user = user;
		this.dealer = dealer;
		this.scanner = scanner;
		
	}
	
    public void initHands() {
    	
    	
    	System.out.println("  .  .  .  ");
    	
    	user.getHand().addCard(deck.Draw());
    	dealer.getHand().addCard(deck.Draw());
    	user.getHand().addCard(deck.Draw());
    	dealer.getHand().addCard(deck.Draw());
    	// HAND + SCORE
    	System.out.println("|| CARDS SET!!! ||");
    	System.out.println("Your cards, play them well");
    	user.getHand().showHand();
    	System.out.println("Your total score atm is: " + YELLOW + user.getHand().getScore() + RESET);
    	// ENTER BET
    	System.out.println("Type the amount willing to bet: ");
    	bet = scanner.nextInt();
    	while(bet > user.getCash() || bet <= 0) {
    		System.out.println("Negative/null or exceeding value entered for the bet, please enter a valid bet: ");
    		bet = scanner.nextInt();
    	}
    	scanner.nextLine();
    }
    public Deck getDeck() {
    	return this.deck;
    }
    public void initRound1() {
    	System.out.println("|| ROUND 1 ||");
    	
    	System.out.println("Dealer 1st card: " + dealer.getHand().getCards().get(0));
    	System.out.println("Dealers 1st card's score: " + YELLOW + dealer.getHand().getCards().get(0).getValue() + RESET);
    	
    	printEvilDealer();
    	System.out.println("Do you want to hit or stand?");
    	
    	
    }
    public void initRound2() {
    	String hitOrstand;
    	hitOrstand = scanner.nextLine().toLowerCase().trim();
    	
    	System.out.println("|| ROUND 2 ||");
    	if(hitOrstand.equals("hit")) 
    	{
    		System.out.println("You've chosen to HIT, good luck!");
    		System.out.println("|| DRAWING ANOTHER CARD ||");
    		System.out.println("  .  .  .  ");
	        System.out.println("\n(Press Enter to continue...)");
	        scanner.nextLine();
    		
    		System.out.print("Your ");
    		user.getHand().addCard(deck.Draw());
    		user.getHand().showHand();
    		System.out.println("Your new score is: " + YELLOW + user.getHand().getScore() + RESET);
    		
    		if(user.getHand().getScore() > 21) 
    		{
    			System.out.println("|| BUUUUSSST!!! ||");
    			System.out.println("OOPS! seems like you have gone over 21, nice try");
    			System.out.println("You have lost " + bet + "$");
    			user.addCash(-bet);
    	        System.out.println("\n(Press Enter to continue...)");
    	        scanner.nextLine();
    		}
    		else 
    		{
    			System.out.println("|| REVEALING DEALERS SECOND CARD ||");
    			System.out.println("  .  .  .  ");
    	        System.out.println("\n(Press Enter to continue...)");
    	        scanner.nextLine();
    			System.out.println("Dealer's hand:");
    			dealer.getHand().showHand();
    			System.out.println("Dealer's score: " + YELLOW + dealer.getHand().getScore());
    			if(dealer.getHand().getScore() > user.getHand().getScore()) 
    			{
    				System.out.println("|| DEALER WON ||");
        			System.out.println("You have lost " + bet + "$"+RESET);
        			user.addCash(-bet);
    				System.out.println("Keep playing while the cards are hot, Jimmy's college isn't going to pay itself.");
        	        System.out.println("\n(Press Enter to PLAY AGAIN)");
        	        scanner.nextLine();
    			}
    			else if(dealer.getHand().getScore() < user.getHand().getScore())
    			{
    				System.out.println("|| YOU WON !!! ||");
        			System.out.println("You have won " + bet + "$"+RESET);
        			user.addCash(bet);
    				System.out.println("Keep going, Jimmy's college isn't going to pay itself.");
        	        System.out.println("\n(Press Enter to PLAY AGAIN)");
        	        scanner.nextLine();
    			}
    			else
    			{
    				System.out.println("|| DRAW ||");
        			System.out.println("Wow a draw, must mean something..."+RESET);
    				System.out.println("Keep going, Jimmy's college isn't going to pay itself.");
        	        System.out.println("\n(Press Enter to PLAY AGAIN)");
        	        scanner.nextLine();
    			}
    		}
    	}
    	else 
    	{
    		System.out.println("You've chosen to STAND, good luck!");
    		System.out.println("  .  .  .  ");
	        System.out.println("\n(Press Enter to continue...)");
	        scanner.nextLine();
	        
	        System.out.println("|| REVEALING DEALERS SECOND CARD ||");
			System.out.println("  .  .  .  ");
	        System.out.println("\n(Press Enter to continue...)");
	        scanner.nextLine();
			System.out.println("Dealer's hand:");
			dealer.getHand().showHand();
			System.out.println("Dealer's score: " + YELLOW + dealer.getHand().getScore());
			if(dealer.getHand().getScore() > user.getHand().getScore()) 
			{
				System.out.println("|| DEALER WON ||");
    			System.out.println("You have lost " + bet + "$"+RESET);
    			user.addCash(-bet);
				System.out.println("Keep playing while the cards are hot, Jimmy's college isn't going to pay itself.");
    	        System.out.println("\n(Press Enter to PLAY AGAIN)");
    	        scanner.nextLine();
			}
			else if(dealer.getHand().getScore() < user.getHand().getScore())
			{
				System.out.println("|| YOU WON !!! ||");
    			System.out.println("You have won " + bet + "$"+RESET);
    			user.addCash(bet);
				System.out.println("Keep going, Jimmy's college isn't going to pay itself.");
    	        System.out.println("\n(Press Enter to PLAY AGAIN)");
    	        scanner.nextLine();
			}
			else
			{
				System.out.println("|| DRAW ||");
    			System.out.println("Wow a draw, must mean something..."+RESET);
				System.out.println("Keep going, Jimmy's college isn't going to pay itself.");
    	        System.out.println("\n(Press Enter to PLAY AGAIN)");
    	        scanner.nextLine();
			}
		
    	}
    	
    	
    	
    }
    public void printEvilDealer() {
    	// Definición de pinceles (Colores de fondo para pintar bloques)
        String M = "\u001B[48;5;52m";  // Marrón Cuero (Mesa/Fondo)
        String S = "\u001B[48;5;223m"; // Piel (Skin)
        String T = "\u001B[48;5;232m"; // Traje Negro (Tuxedo)
        String C = "\u001B[48;5;255m"; // Camisa Blanca
        String P = "\u001B[48;5;196m"; // Pajarita Roja
        
        // Colores de texto para detalles
        String RED_T = "\u001B[31m";
        String BLACK = "\u001B[30m";
        String GOLD_T = "\u001B[38;5;220m";
        String GRAY_T = "\u001B[90m";
        String RESET = "\u001B[0m";
        String TABLE_GREEN = "\u001B[48;5;22m";
        String BRIGHT_WHITE = "\u001B[47m";
        String BG_BROWN = "\u001B[48;5;94m";    
        

        System.out.println(M + "      " + RED_T + ".|||||||                                     " + RESET);
        System.out.println(M + "     " + S + "        " + M + "          " + RED_T + "WELCOME TO MY TABLE" + RESET);
        System.out.println(M + "    " + S + "  " + BLACK + "ಠ" + S + "    " + BLACK + "ಠ" + S + "  " + M + "         " + GRAY_T + "The house always wins..." + RESET);
        System.out.println(M + "    " + S + "    " + BLACK + "👃" + S + "    " + M + "                                     " + RESET);
        System.out.println(M + "    " + S + "   " + BLACK + "====" + S + "   " + M + "                      " + RESET);
        System.out.println(M + "     " + S + "________" + M + "                           " + RESET);
        
        // El Cuello con Pajarita
        System.out.println(M + "     " + T + "___" + C + " " + P + " " + C + " " + T + "___" + M + "                                 " + RESET);
        
        // El Traje (Hombros y Pecho)
        System.out.println(M + "    " + T + "/    " + C + " " + P + " " + T + "  \\" + M + "        " + GOLD_T + "  JIMMY'S DEBT: 10.000$" + RESET);
        System.out.println(M + "   " + T + "/    " + C + " " + C + "    "+T+"    \\" + M + "         Current Score: " +GOLD_T+ user.getHand().getScore() + RESET);
        
        // Brazos y Reloj de Oro
        System.out.println(M + "  " + T + "/      " + C + "| |" + T + "     \\" + M + "      " + RESET);
        System.out.println(M + " " + T + "|       " + C + "| |" + T + "      |" + M + "     " + RESET);
        System.out.println(BG_BROWN+"  "+TABLE_GREEN+"   "+BRIGHT_WHITE+"  "+TABLE_GREEN+"   "+BRIGHT_WHITE+"  "+TABLE_GREEN+"     "+BG_BROWN+"  " + RESET);
        System.out.println(GRAY_T + " ==================     " + RESET);
    }
    
   
}
   
