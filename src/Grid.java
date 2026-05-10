public class Grid {
    private static final int SIZE = 4;
    private Cell[][] cells;
    private int emptyRow;
    private int emptyCol;

    public Grid(Deck deck) {
        this.cells = new Cell[SIZE][SIZE];
        this.emptyRow = -1;
        this.emptyCol = -1;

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
            if (this.cells[row][col].getCard() == null) {
                System.out.print(".  ");
            } else {
                System.out.print(this.cells[row][col].getCard() + "  ");
            }
        }
        System.out.println();
    }
    }
    

    public Card removeCard(int row, int col) {
    // retire une carte cachée de la grille et garde la position de la case vide

    Cell cell = getCell(row, col);

    if (cell.getCard() == null) {
        throw new IllegalArgumentException("Cette case est déjà vide.");
    }

    if (cell.getCard().getVisible()) {
        throw new IllegalArgumentException("Cette carte est déjà visible.");
    }

    Card removedCard = cell.getCard();

    // la carte retirée devient visible au centre du jeu
    removedCard.setVisible(true);

    cell.setCard(null);

    this.emptyRow = row;
    this.emptyCol = col;

    return removedCard;
    }


    public void insertCard(Card card, Direction direction) {//pour insèrer une carte     
    if (emptyRow == -1 || emptyCol == -1) {
        throw new IllegalStateException("Il n'y a pas de case vide.");
    }

    Cell emptyCell = getCell(emptyRow, emptyCol);
    if (emptyCell.getNeighbor(direction) == null) {
        throw new IllegalArgumentException("Insertion directe interdite.");
    }

    card.setVisible(true);
    emptyCell.shift(direction, card);
    this.emptyRow = -1;
    this.emptyCol = -1;
}
public int calculateScore() {
    int score = 0;

    for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
            score = score + this.cells[row][col].getScoreValue();
        }
    }

    return score;
}
}