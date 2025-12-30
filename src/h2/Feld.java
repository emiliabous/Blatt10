package h2;

public class Feld {
	private boolean boese; // initialisierung boese

	public boolean getBoese() {
		return boese;
	}

	public void setBoese(boolean boese) {
		this.boese = boese;
	}

	private char direction; // initialisierung direction

	public char getDirection() {
		return direction;
	}

	public void setDirection(char direction) {
		this.direction = direction;
	} 

	public Feld(boolean boese, char direction) { // Konstruktor
		this.boese = boese;
		this.direction = direction;
	}
}
