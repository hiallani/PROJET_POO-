import java.util.EnumMap;
public class Cell {
    private Card card;

    private EnumMap<Direction, Cell> neighbors;// j'ai utilisé EnumMap car les clés sont les directions de l'enum Direction

    public Cell(Card card) {
        this.card = card;

        // au début, la case n'a pas encore de voisines ajoutées
        this.neighbors = new EnumMap<>(Direction.class);
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public Cell getNeighbor(Direction direction) {
        return neighbors.get(direction);
    }

    public void setNeighbor(Direction direction, Cell neighbor) {
        this.neighbors.put(direction, neighbor);

        // si la voisine existe, on ajoute aussi le lien inverse
        if (neighbor != null) {
            if (direction == Direction.UP) {
                neighbor.neighbors.put(Direction.DOWN, this);
            }

            if (direction == Direction.DOWN) {
                neighbor.neighbors.put(Direction.UP, this);
            }

            if (direction == Direction.LEFT) {
                neighbor.neighbors.put(Direction.RIGHT, this);
            }

            if (direction == Direction.RIGHT) {
                neighbor.neighbors.put(Direction.LEFT, this);
            }
        }
    }
}