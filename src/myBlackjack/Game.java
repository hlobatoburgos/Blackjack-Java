package myBlackjack;

import java.util.Scanner;

public class Game {
	
    public static final String GREEN = "\u001B[32m";
    public static final String RESET = "\u001B[0m";
    public static final String YELLOW = "\u001B[33m";
	
	private String difficulty;
	public Player user;
	public Player dealer;
	public Round round;
	private Scanner scanner;
	
	public Game(Scanner scanner){
		this.scanner = scanner;
		this.user = new Player();
		this.dealer = new Player();
		this.round = new Round(this.scanner, this.user, this.dealer);
	}
	
	int cardToReveal = 0;
    public void initGame() {
        System.out.println(GREEN + "================================================================");
        System.out.println("                THE LAST GAMBLE: HENDRIX CASINO");
        System.out.println("================================================================" + RESET);
        System.out.println(GREEN +"               .------.                    ");
        System.out.println(GREEN +"               |A .   |                    ");
        System.out.println(GREEN +"               | / \\  |   .----.");
        System.out.println(GREEN +"               |(_,_) |  |K /\\ |");
        System.out.println(GREEN +"               |  I  A|  | /  \\|");
        System.out.println(GREEN +"               `------'  | \\  /|");
        System.out.println(GREEN +"                         |  \\/ K|");
        System.out.println(GREEN +"                         `------'");
        
        System.out.println("\n" + YELLOW + "[ THE STORY ]" + RESET);
        System.out.println("You need to pay for little Jimmy's college, but you're flat broke.");
        System.out.println("The deadline is tomorrow. If you don't pay, his dreams end here.");
        System.out.println("\n(Press Enter to continue...)");
        scanner.nextLine();

        System.out.println("The letter from the University of Málaga sits heavy in your pocket.");
        System.out.println("'Final Notice,' it says. Jimmy's future hangs by a single thread.");
        System.out.println("He can't end up like you, working double shifts at the docks.");
        System.out.println("\n(Press Enter to continue...)");
        scanner.nextLine();

        System.out.println("You look at the empty driveway where your '78 Moto used to be.");
        System.out.println("The only thing you ever truly owned, sold to a collector for");
        System.out.println("a few plastic chips. It's all you have left.");
        System.out.println("\n(Press Enter to continue...)");
        scanner.nextLine();

        System.out.println("The casino air is thick with smoke. The dealer stares at you.");
        System.out.println("He doesn't care about Jimmy. He only cares about the house.");
        System.out.println("But tonight, the house is going to pay.");
        
        System.out.println("\n" +"\u001B[37m" + 
                           " OBJECTIVE: Reach 10,000$ or lose everything. " + RESET);
        
        System.out.println("\n" + GREEN + "================================================================");
        System.out.println("The cards are being shuffled. Don't let him down.");
        System.out.println("================================================================" + RESET);
        
        System.out.println("\n(Press Enter to start the game...)");
        scanner.nextLine(); 
    }
    public void setGamemode() {
    	
    	System.out.println("Select difficulty -> easy ( 5000$ ) normal ( 2000$ ) hard ( 500$ )");
    	System.out.println("|| EASY: dealer 2000$ ||NORMAL: dealer 2000$ || HARD : dealer 1000$ ||");
    	
    	difficulty = scanner.nextLine().toLowerCase();
   
    	System.out.println("  .  .  .  ");
    	
    	if(difficulty.equals("easy")){
    		System.out.println("|| GAME SET TO EASY || Chip Balance = 5000$");
    		user.addCash(5000);
    		dealer.addCash(2000);
    	}
    	else if(difficulty.equals("normal")) {
    		System.out.println("|| GAME SET TO NORMAL || Chip Balance = 2000$");
    		user.addCash(2000);
    		dealer.addCash(2000);
    	}
    	else {
    		System.out.println("|| GAME SET TO HARD || Chip Balance = 500$");
    		user.addCash(500);
    		dealer.addCash(1000);
    	}
    }
}
