package h1;

public class H1_main {

    public static void main(String[] args) {
        // Grid-Größe definieren
        int rows = 5;
        int cols = 5;

        // Startmuster erstellen (lebendige Zellen)
        Cell[] startCells = {
            new Cell(0, 1), // lebendige Zelle bei (0,1)
            new Cell(1, 1), // lebendige Zelle bei (1,1)
            new Cell(2, 2), // lebendige Zelle bei (2,2)
            new Cell(2, 3), // lebendige Zelle bei (2,3)
            new Cell(3, 1)  // lebendige Zelle bei (3,1)
        };

        // Grid erstellen
        Grid grid = new Grid(startCells, rows, cols);

        // Ausgangszustand anzeigen
        System.out.println("=== Startzustand ===");
        printGrid(grid);

        // n Generationen berechnen
        int generations = 2;
        for (int i = 1; i <= generations; i++) {
            grid.computeNextGen();
            System.out.println("=== Generation " + i + " ===");
            printGrid(grid);
        }
    }

    // Methode zum Ausgeben des Grids in der Konsole
    private static void printGrid(Grid grid) {
        Cell[][] gridArray = grid.getGridArray();
        for (Cell[] row : gridArray) {
            for (Cell c : row) {
                System.out.print(c.getAlive() ? "1 " : "0 ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

