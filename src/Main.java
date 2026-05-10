import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deck deck = new Deck();

        System.out.print("Nom du joueur 1 : ");
        Player player1 = new Player(scanner.nextLine(), deck);

        System.out.print("Nom du joueur 2 : ");
        Player player2 = new Player(scanner.nextLine(), deck);

        Player[] players = {player1, player2};

        // il y a 16 tours car chaque grille contient 16 cartes cachées
        for (int round = 0; round < 16; round++) {
            System.out.println();
            System.out.println("===== Tour " + (round + 1) + " =====");

            ArrayList<Card> centerCards = new ArrayList<Card>();

            // chaque joueur retire une carte cachée de sa grille
            for (int i = 0; i < players.length; i++) {
                Player player = players[i];

                System.out.println();
                System.out.println("Grille de " + player.getName());
                player.getGrid().display();

                Card removed = askCardToRemove(scanner, player);
                centerCards.add(removed);
            }

            // le premier joueur qui choisit change à chaque tour
            int firstPlayerIndex = round % 2;
            int secondPlayerIndex = 1 - firstPlayerIndex;

            chooseAndInsert(scanner, players[firstPlayerIndex], centerCards);
            chooseAndInsert(scanner, players[secondPlayerIndex], centerCards);
        }

        System.out.println();
        System.out.println("===== Fin de la partie =====");

        System.out.println(player1.getName() + " : " + player1.getScore() + " points");
        System.out.println(player2.getName() + " : " + player2.getScore() + " points");

        if (player1.getScore() < player2.getScore()) {
            System.out.println("Gagnant : " + player1.getName());
        } else if (player2.getScore() < player1.getScore()) {
            System.out.println("Gagnant : " + player2.getName());
        } else {
            System.out.println("Egalité.");
        }

        scanner.close();
    }

    private static Card askCardToRemove(Scanner scanner, Player player) {
        while (true) {
            try {
                System.out.print(player.getName() + ", ligne de la carte à retirer (A-D) : ");
                int row = readRow(scanner.nextLine());

                System.out.print(player.getName() + ", colonne de la carte à retirer (1-4) : ");
                int col = readCol(scanner.nextLine());

                return player.getGrid().removeCard(row, col);
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private static void chooseAndInsert(Scanner scanner, Player player, ArrayList<Card> centerCards) {
        System.out.println();
        System.out.println(player.getName() + " doit choisir une carte du centre.");

        while (true) {
            try {
                displayCenterCards(centerCards);

                System.out.print("Choix de la carte : ");
                int choice = Integer.parseInt(scanner.nextLine()) - 1;

                if (choice < 0 || choice >= centerCards.size()) {
                    throw new IllegalArgumentException("Choix invalide.");
                }

                Card chosenCard = centerCards.remove(choice);

                System.out.println("Grille de " + player.getName());
                player.getGrid().display();

                System.out.print("Direction du décalage (UP, DOWN, LEFT, RIGHT) : ");
                Direction direction = readDirection(scanner.nextLine());

                player.getGrid().insertCard(chosenCard, direction);
                return;

            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private static void displayCenterCards(ArrayList<Card> centerCards) {
        System.out.println("Cartes au centre :");

        for (int i = 0; i < centerCards.size(); i++) {
            System.out.println((i + 1) + " - " + centerCards.get(i));
        }
    }

    private static int readRow(String text) {
        text = text.toUpperCase();

        if (text.equals("A")) {
            return 0;
        }

        if (text.equals("B")) {
            return 1;
        }

        if (text.equals("C")) {
            return 2;
        }

        if (text.equals("D")) {
            return 3;
        }

        throw new IllegalArgumentException("La ligne doit être A, B, C ou D.");
    }

    private static int readCol(String text) {
        int col = Integer.parseInt(text);

        if (col < 1 || col > 4) {
            throw new IllegalArgumentException("La colonne doit être entre 1 et 4.");
        }

        return col - 1;
    }

    private static Direction readDirection(String text) {
        text = text.toUpperCase();

        if (text.equals("UP")) {
            return Direction.UP;
        }

        if (text.equals("DOWN")) {
            return Direction.DOWN;
        }

        if (text.equals("LEFT")) {
            return Direction.LEFT;
        }

        if (text.equals("RIGHT")) {
            return Direction.RIGHT;
        }

        throw new IllegalArgumentException("Direction invalide.");
    }
}