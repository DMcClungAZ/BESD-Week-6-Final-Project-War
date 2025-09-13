package week06JavaFinalProjectWar;



public class App {

	
	

	public static void main(String[] args) {

		
		
		
		// Instantiate a Deck and two players, call the shuffle method on the deck.
		System.out.println("All four suits:");
		Deck deck = new Deck();
		deck.describe();
		
		System.out.println();
		System.out.println("All cards in the deck are shuffled:");
		deck.shuffle();
		deck.describe();
		
		System.out.println();
		System.out.println("@@@@@ Let the games begin!! @@@@@");
		
		
		// Using a traditional for loop, iterate 52 times calling the Draw method on the
		// other player each iteration.

		Player player1 = new Player("Player 1");
		Player player2 = new Player("Player 2");

		for (int i = 0; i < 52; i++) { 				// 52 iterations
			if (i % 2 == 0) {					 	// player1 draws on even iterations and player2 draws on odd iterations.
				player1.getHand().add(deck.draw());
						
			} else {
				player2.getHand().add(deck.draw());				
			}
		}

		// Using a traditional for loop, iterate 26 times and call the flip method for
		// each player

		for (int i = 0; i < 26; i++) { 		// same as above but with 26 iterations alternating players as they flip the cards up.
										
			

		

		// Compare the value of each card returned by the player's flip methods. Call
		// the increment score method on the player whose card has the higher value.
			System.out.println();
			System.out.println("-----------------------------------");
			System.out.println("Round " + (i + 1));		//prints the round

		Card card1 = player1.flip();					//flip method for both players with the describe method to show the cards after the flip.
		Card card2 = player2.flip();
		System.out.print("Player 1's card is ");
		card1.describe();
		System.out.print("Player 2's card is ");
		card2.describe();
		

		if (card1.getValue() > card2.getValue()) {			//shows the value of the cards and increments the score of the winner of the round.
			player1.incrementScore();
			System.out.println("\t" + "**** " + player1.getName() + " wins this round! ****");
		} else if (card2.getValue() > card1.getValue()) {
				player2.incrementScore();
				System.out.println("\t" + "**** " + player2.getName() + " wins this round! ****");
			} else {
				System.out.println("It's a tie!");
			}
		

		// After the loop compare the final score.
		
		System.out.println(player1.getName() + "'s tally: " + player1.getScore());
		System.out.println(player2.getName() + "'s tally: " + player2.getScore());

		
		}
		System.out.println("------------------------------------------");
		System.out.println("---------------GAME OVER------------------");		//When the game ends, the final scores are tallied and a champion is declared!
		System.out.println("------------------------------------------");
		System.out.println(player1.getName() + "'s final tally is " + player1.getScore());
		System.out.println(player2.getName() + "'s final tally is " + player2.getScore());
		
		if (player1.getScore() > player2.getScore()) {
			System.out.println(">>>>> Player 1 is the champion! <<<<<");
		} else {
			if (player2.getScore() > player1.getScore()) {
				System.out.println(">>>>> Player 2 is the champion! <<<<<");
			} else {
				System.out.println("...(: The scores are even. It's a draw! :)...");
			}
		}

	}// END OF MAIN

}// END OF CLASS
