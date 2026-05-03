public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        Grid grid = new Grid(deck);
        System.out.println("Question 1 OK : grille initialisée.");
        System.out.println("Taille de la grille : " + grid.getSize() + " x " + grid.getSize());
        System.out.println("Cartes restantes dans le paquet : " + deck.size());
        Cell cellA1 = grid.getCell(0, 0);
        System.out.println("A1 a une voisine à droite : " + (cellA1.getNeighbor(Direction.RIGHT) != null));
        System.out.println("A1 a une voisine en bas : " + (cellA1.getNeighbor(Direction.DOWN) != null));
        System.out.println("A1 a une voisine à gauche : " + (cellA1.getNeighbor(Direction.LEFT) != null));
        System.out.println("A1 a une voisine en haut : " + (cellA1.getNeighbor(Direction.UP) != null));
    

        //question 2
        System.out.println("Question 2 : affichage de la grille");
        grid.display();
    }
}