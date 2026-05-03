public class Grid {
    private static final int SIZE = 4;
    private Cell[][] cells;

    public Grid(Deck deck) {
        this.cells = new Cell[SIZE][SIZE];

        initializeCells(deck);
        initializeNeighbors();
    }

    // Crée les 16 cases de la grille avec une carte tirée du paquet
    private void initializeCells(Deck deck) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col] = new Cell(deck.draw());
            }
        }
    }

    // ça Relie les cases entre elles
    private void initializeNeighbors() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {

                if (row > 0) {
                    cells[row][col].setNeighbor(Direction.UP, cells[row - 1][col]);
                }

                if (col > 0) {
                    cells[row][col].setNeighbor(Direction.LEFT, cells[row][col - 1]);
                }
            }
        }
    }

    public Cell getCell(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            throw new IllegalArgumentException("Position invalide.");
        }

        return cells[row][col];
    }

    public int getSize() {
        return SIZE;
    }

    public void display() {
    System.out.println("Grille :");
    System.out.println("   1  2  3  4");

    for (int row = 0; row < SIZE; row++) {
        char letter = (char) ('A' + row);
        System.out.print(letter + "  ");

        for (int col = 0; col < SIZE; col++) {
            System.out.print(this.cells[row][col].getCard() + "  ");
        }

        System.out.println();
    }
}
}