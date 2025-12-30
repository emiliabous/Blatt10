package h2;

public class Spielbrett {
	private Feld[][] brett; // initialisierung brett

	public Feld[][] getBrett() {
		return this.brett;
	}

	public void setBrett(Feld[][] brett) {
		this.brett = brett;
	}

	private int dim; // intialisierung Dimension

	public int getDim() {
		return this.dim;
	}

	public void setDim(int dim) {
		this.dim = dim;
	}

	// Konstruktor:
	public Spielbrett(int dim) {
		this.dim = dim;
		this.brett = new Feld[dim][dim];
	}
}