package h1;

public class Cell {
	private int indexRow; // Reihenindex

	public int getIndexRow() {
		return this.indexRow;
	}

	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}

	private int indexCol; // Spaltenindex

	public int getIndexCol() {
		return this.indexCol;
	}

	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}

	private boolean alive; // Lebensstatus

	public boolean getAlive() {
		return this.alive;
	}

	public void setAlive(boolean b) {
		this.alive = b;
	}

	private int numLivingNeighbours; // Anzahl lebender Nachbarn

	public int getNumLivingNeighbours() {
		return this.numLivingNeighbours;
	}

	public void setNumLivingNeighbours(int numLivingNeighbours) {
		this.numLivingNeighbours = numLivingNeighbours;
	}

	private boolean isAliveNextGen; // Lebensstatus der nächsten Generation

	public boolean getIsAliveNextGen() {
		return this.isAliveNextGen;
	}

	public void setIsAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}

	// Konstruktor Cell 1:
	public Cell(int indexRow, int indexCol) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
	}

	// Konstruktor 2:
	public Cell(int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
	}

	// Methode, die lebende Nachbarn zählt
	public void countLivingNeighbours(Cell[][] gridArray) {
		int k = 0; // Zählerindizes initialisieren
		int[] a = { -1, 0, 1 };
		for (int neighbourRow : a) {
			for (int neighbourCol : a) {

				if (neighbourRow == 0 && neighbourCol == 0) {
					continue;
				}
				int newRow = this.getIndexRow() + neighbourRow;
				int newCol = this.getIndexCol() + neighbourCol;

				if (newRow >= 0 && newRow < gridArray.length) {
					if (newCol >= 0 && newCol < gridArray[newRow].length) {
						if (gridArray[newRow][newCol].getAlive() == true) {
							k++;
						}
					}
				}
			}
		}
		this.setNumLivingNeighbours(k);
		this.decideNextStatus();

	}

	private void decideNextStatus() {
		if (this.alive == true) {
			if (this.numLivingNeighbours > 3 || this.numLivingNeighbours < 2) {
				setIsAliveNextGen(false);
			} else {
				setIsAliveNextGen(true);
			}
		} else {
			if (this.numLivingNeighbours == 3) {
				setIsAliveNextGen(true);
			} else {
				setIsAliveNextGen(false);
			}
		}
	}
}
