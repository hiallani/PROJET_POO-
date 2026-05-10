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
    
    public Card shift(Direction direction, Card newCard) {//décalage 
    Cell nextCell = this.getNeighbor(direction);

    
    if (nextCell == null) {// si nextCell est null, ça veut dire qu'on est arrivé au bord de la grille
        Card oldCard = this.card;
        this.card = newCard;
        return oldCard;
    }
    Card cardToMove = nextCell.shift(direction, newCard);

    Card oldCard = this.card;
    this.card = cardToMove;

    return oldCard;
}
public boolean hasSameNeighborValue() {
    // cette méthode vérifie si la carte a une voisine avec la même valeur

    if (this.card == null) {
        return false;
    }

    Cell up = this.getNeighbor(Direction.UP);
    Cell down = this.getNeighbor(Direction.DOWN);
    Cell left = this.getNeighbor(Direction.LEFT);
    Cell right = this.getNeighbor(Direction.RIGHT);

    if (up != null && up.getCard() != null && up.getCard().getValue() == this.card.getValue()) {
        return true;
    }

    if (down != null && down.getCard() != null && down.getCard().getValue() == this.card.getValue()) {
        return true;
    }

    if (left != null && left.getCard() != null && left.getCard().getValue() == this.card.getValue()) {
        return true;
    }

    if (right != null && right.getCard() != null && right.getCard().getValue() == this.card.getValue()) {
        return true;
    }

    return false;
}

public int getScoreValue() {
    
    

    if (this.card == null) {// si la carte a une voisine de même valeur, elle est neutralisée
        return 0;
    }

    if (hasSameNeighborValue()) {
        return 0;
    }

    return this.card.getValue();// sinon elle compte sa valeur dans le score
}
}