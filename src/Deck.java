import java.util.ArrayList;
import java.util.Random;

public class Deck {
    private ArrayList<Card> cards;
    private Random random;

    public Deck() {
        this.cards = new ArrayList<Card>();
        this.random = new Random();

        // dans le jeu, il y a 100 cartes :
        // 10 cartes de chaque valeur entre 1 et 10
        for (int value = 1; value <= 10; value++) {
            for (int i = 0; i < 10; i++) {
                this.cards.add(new Card(value));
            }
        }
    }

    public Card draw() {
        if (this.cards.isEmpty()) {
            throw new IllegalStateException("Le paquet est vide.");
        }

        // je choisis une position au hasard dans la liste
        int index = this.random.nextInt(this.cards.size());

        // je retire la carte à cette position
        return this.cards.remove(index);
    }

    public int size() {
        return this.cards.size();
    }
}