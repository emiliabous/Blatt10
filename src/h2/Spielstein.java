package h2;

public class Spielstein {
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;

	public int getCurrentRow() {
		return currentRow;
	}

	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}

	public int getCurrentCol() {
		return currentCol;
	}

	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	public Spielbrett getBrett() {
		return brett;
	}

	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}

	// Konstruktor:
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.brett = brett;
		this.currentRow = indexRow;
		this.currentCol = indexCol;
	}

	// Methode movesOut:

	private boolean movesOut() {
		Feld[][] grid = this.brett.getBrett();
		if (currentRow == 0 && grid[currentRow][currentCol].getDirection() == 'U') {
			return true;
		}
		if (currentCol == 0 && grid[currentRow][currentCol].getDirection() == 'L') {
			return true;
		}
		if (currentRow == brett.getDim() - 1 && grid[currentRow][currentCol].getDirection() == 'D') {
			return true;
		}
		if (currentCol == brett.getDim() - 1 && grid[currentRow][currentCol].getDirection() == 'R') {
			return true;
		}
		return false;
	}

	// Methode go: 
	public void go(int n) {
		for (int schritt = 0; schritt < n; schritt++) {
			Feld[][] grid = this.brett.getBrett();
			if (grid[currentRow][currentCol].getBoese() == true) {
				continue;
			}
			if (this.movesOut() == true) {
				continue;
			}
			switch (grid[currentRow][currentCol].getDirection()) {
			case 'U': {
				this.currentRow--;
				break;
			}
			case 'D': {
				this.currentRow++;
				break;
			}
			case 'L': {
				this.currentCol--;
				break;
			}
			case 'R': {
				this.currentCol++;
				break;
			}
			}
		}
	}
}
