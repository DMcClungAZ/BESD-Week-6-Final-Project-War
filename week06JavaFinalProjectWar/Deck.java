package week06JavaFinalProjectWar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

	List<Card> cards = new ArrayList<>();

	Deck() { // OR cards.add("Tw0 of Hearts");???
		String[] names = {"Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen",
				"King", "Ace"};
		String[] suits = {"Clubs", "Hearts", "Spades", "Diamonds"};

		for (String suit : suits) {
			int count = 2;
			for (int i = 0; i < 13; i++) {
				Card card = new Card(names[i] + " of " + suit, count);	//instantiates object of the Card class and calls the constructor.
				this.cards.add(card); 
				count++;				
			} 

		}

	}

	public Card draw() {
		Card card = this.cards.remove(0);
		return card;
	}

	public List<Card> getCards() {
		return cards;
	}

	public void setCards(List<Card> cards) {
		this.cards = cards;
	}

	public void describe() { // uses the describe Method.class for each card in this.cards (this captures
								// each card in the field for deck)
		for (Card card : this.cards) {
			card.describe(); // call the describe method to print the cards
		}
	}

	public void shuffle() {
		Collections.shuffle(this.cards); // I had to import Collection.java.util to use Shuffle.

	}

}// END OF CLASS
