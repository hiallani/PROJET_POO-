import java.util.ArrayList;

public class AIPlayer extends Player {
    public AIPlayer(String name, Deck deck) {
        super(name, deck);
    }

    // Phase 1 : L'IA retire la première carte cachée qu'elle trouve
    public Card chooseCardToRemove() {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                Cell cell = getGrid().getCell(r, c);
                if (cell.getCard() != null && !cell.getCard().getVisible()) {
                    System.out.println(getName() + " (IA) retire la carte en " + (char)('A' + r) + (c + 1));
                    return getGrid().removeCard(r, c);
                }
            }
        }
        return null; 
    }

    // Phase 2 : L'IA simule tous les coups et choisit le meilleur
    public void playTurn(ArrayList<Card> centerCards) {
        System.out.println("\nAu tour de " + getName() + " (IA) d'insérer une carte.");
        this.getGrid().display();

        int bestCardIndex = 0;
        Direction bestDir = Direction.UP;
        int minScore = Integer.MAX_VALUE;

        for (int i = 0; i < centerCards.size(); i++) {
            for (Direction dir : Direction.values()) {
                try {
                    // Simulation sur une copie de la grille
                    Grid simulation = new Grid(this.getGrid());
                    simulation.insertCard(centerCards.get(i).copy(), dir);
                    
                    int scoreFinal = simulation.calculateScore();
                    if (scoreFinal < minScore) {
                        minScore = scoreFinal;
                        bestCardIndex = i;
                        bestDir = dir;
                    }
                } catch (Exception e) {
                    // Direction interdite pour cette simulation
                }
            }
        }

        Card chosen = centerCards.remove(bestCardIndex);
        this.getGrid().insertCard(chosen, bestDir);
        
        System.out.println("\nGrille de " + getName() + " (IA) après insertion :");
        this.getGrid().display();
        System.out.println(getName() + " a placé le " + chosen.getValue() + " avec Direction " + bestDir);
    }
}
