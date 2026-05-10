public class Player {
    private String name;
    private Grid grid;

    public Player(String name, Deck deck) {
        this.name = name;
        this.grid = new Grid(deck);
    }

    public String getName() {
        return name;
    }

    public Grid getGrid() {
        return grid;
    }

    public int getScore() {
        return this.grid.calculateScore();
    }
}