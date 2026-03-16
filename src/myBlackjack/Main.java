package myBlackjack;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        
    	Scanner scanner = new Scanner(System.in);
    	Game game = new Game(scanner);
    	
        // INIT GAME AND SET GAMEMODE
        game.initGame();
        game.setGamemode();
        // INIT ROUND, SHUFFLE AND INIT HANDS FOR THE ROUND
        while(game.user.getCash() > 0 && game.user.getCash() < 10000) {
        	
        	game.round.getDeck().Shuffle();
        	game.round.initHands();
        	game.round.initRound1();
        	game.round.initRound2();
        	game.round.user.getHand().resetHand();
        	game.round.dealer.getHand().resetHand();
        }
        if(game.user.getCash() == 0)
        {
        	printBadEnding();
        }
        else
        {
        	printGoodEnding();
        }
        // CLOSE CASINO
        System.out.println("Closing the casino... See you soon!");
        scanner.close();
    }
    static void printBadEnding() {
        String RED_BG = "\u001B[41m";
        String BLACK_TEXT = "\u001B[30m";
        String WHITE_TEXT = "\u001B[97m";
        String RESET = "\u001B[0m";

        System.out.println(RED_BG + BLACK_TEXT + "####################################################" + RESET);
        System.out.println(RED_BG + BLACK_TEXT + "#                BAD ENDING: BROKE                 #" + RESET);
        System.out.println(RED_BG + BLACK_TEXT + "####################################################" + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "                                                  " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "  The Dealer leans forward and whispers:          " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "  'Thanks for the bike... and the rest.'          " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "                                                  " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "  - Your wife has left with the suitcases.        " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "  - The divorce papers are on the empty table.    " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "  - Jimmy looks at you with tears of hatred:      " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "    'I HAD A FUTURE, DAD!'                        " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "                                                  " + RESET);
        System.out.println(RED_BG + WHITE_TEXT + "  You are alone. The lights of the casino dim.    " + RESET);
        System.out.println(RED_BG + BLACK_TEXT + "####################################################" + RESET);
    }
    static void printGoodEnding() {
        String GREEN_BG = "\u001B[42m";
        String BLACK_TEXT = "\u001B[30m";
        String WHITE_TEXT = "\u001B[97m";
        String GOLD_TEXT = "\u001B[38;5;220m";
        String RESET = "\u001B[0m";

        System.out.println(GREEN_BG + BLACK_TEXT + "####################################################" + RESET);
        System.out.println(GREEN_BG + GOLD_TEXT + "  ★ ★ ★ ★ ★   VICTORY: SAVED BY THE CARDS   ★ ★ ★ ★ ★  " + RESET);
        System.out.println(GREEN_BG + BLACK_TEXT + "####################################################" + RESET);
        System.out.println(GREEN_BG + WHITE_TEXT + "                                                  " + RESET);
        System.out.println(GREEN_BG + WHITE_TEXT + "  The Dealer's hands tremble as he counts the bills." + RESET);
        System.out.println(GREEN_BG + WHITE_TEXT + "  'Take it and go... I never want to see you again.'" + RESET);
        System.out.println(GREEN_BG + WHITE_TEXT + "                                                  " + RESET);
        System.out.println(GREEN_BG + GOLD_TEXT + "  - You bought back Jimmy's bike (with upgrades!).  " + RESET);
        System.out.println(GREEN_BG + WHITE_TEXT + "  - Jimmy hugs you with pride: 'YOU'RE THE BEST, DAD!'" + RESET);
        System.out.println(GREEN_BG + WHITE_TEXT + "  - Your wife is cooking your favorite dinner.      " + RESET);
        System.out.println(GREEN_BG + WHITE_TEXT + "  - The college tuition is PAID IN FULL.           " + RESET);
        System.out.println(GREEN_BG + WHITE_TEXT + "                                                  " + RESET);
        System.out.println(GREEN_BG + GOLD_TEXT + "  You walk out into the sunrise, a Legend.         " + RESET);
        System.out.println(GREEN_BG + BLACK_TEXT + "####################################################" + RESET);
    }
}
// 1) WELCOME
// 2) select difficulty -> easy ( 5000$ ) normal ( 2000$ ) hard ( 500$ )
// 3) ask user how much to bet from total cash -> substract from total the entered amount
// 4) dealer gets 2 random cards -> sum (2-21)
// 5) User gets score num (2-21) 
// 6) Reveal dealers 1st card
// 7) ask user if wants to hit(draw one more card) or stand(keep current score)