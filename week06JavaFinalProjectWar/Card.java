package week06JavaFinalProjectWar;

public class Card {
	
	
	private int value;					//2 fields: value which will  be 2-14 and name which will be all 52 card names
	private String name;
	
	Card(String name, int count){		//Card constructor sets those fields for the Class Card
		this.name = name;				//this. sets the fields for this instantiation of the Class
		this.value = count;
		
	}//END OF CLASS

	

	public int getValue() {
		return value;
	}



	public void setValue(int value) {
		this.value = value;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	public void describe() {
		System.out.println(this.name + "--" + this.value);	//describe to print the name of the card and its value.
	}
	

}
