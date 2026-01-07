package h1;

public class Grid {

	private Cell[][] gridArray;

	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}

	public Cell[][] getGridArray() {
		return gridArray;
	}

	public Grid(Cell[] cells, int gridRows, int gridCols) {
		this.gridArray = new Cell[gridRows][gridCols];
		for (int row = 0; row < gridRows; row++) { // Erstellen des Grid
			for (int col = 0; col < gridCols; col++) {
				this.gridArray[row][col] = new Cell(row, col);
				this.gridArray[row][col].setAlive(false); // Setze die Zellsen standardmäßis auf falsch
			}
		}
		for (Cell i : cells) { // Lebensstatus wird korrekt gesetzt
			int indexRow = i.getIndexRow();
			int indexCol = i.getIndexCol();
			if (indexRow < gridRows && indexCol < gridCols) {
				gridArray[indexRow][indexCol].setAlive(true);
			}
		}
		for (Cell[] row : gridArray) {
			for (Cell c : row) {
				c.countLivingNeighbours(this.gridArray);
			}
		}
	}

	public void computeNextGen() {
		for (Cell[] row : this.gridArray) {
			for (Cell c : row) {
				c.countLivingNeighbours(this.gridArray);
			}
		}
		for (Cell[] row : this.gridArray) {
			for (Cell c : row) {
				c.setAlive(c.getIsAliveNextGen());
			}
		}
	}

	public void computeGeneration(int n) {
		for (int i = 0; i < n; i++) {
			this.computeNextGen();
		}
	}
}
