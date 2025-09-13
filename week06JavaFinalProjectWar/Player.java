package week06JavaFinalProjectWar;

import java.util.ArrayList;
import java.util.List;






public class Player {
	
	
	private String name;		// Player fields
	private int score;
	private List<Card> hand = new ArrayList<Card>();
	private Object deck;
	
	
	
	public Player(String name) {		//to construct a Player
		
		this.score = 0;
		this.name = name;
		
		
		}
	public void describe() {
		System.out.println("Name: " + this.name);
		System.out.println("Score: " + this.score);
		
		
		for (Card card : this.hand) {		
			card.describe();
		}
		
	
	
	}
	public Card flip() {
		Card card = this.hand.remove(0);
		return card;
	}

	public Card draw() {		
		Card card = this.hand.remove(0);  
		return card;		 
	}
		
	public void incrementScore() {
		this.score ++;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public List<Card> getHand() {
		return hand;
	}
	public void setHand(List<Card> hand) {
		this.hand = hand;
	}
	public Object getDeck() {
		return deck;
	}
	public void setDeck(Object deck) {
		this.deck = deck;
	}
		
	
	
	
	
	
	
	
	
	

	

}
