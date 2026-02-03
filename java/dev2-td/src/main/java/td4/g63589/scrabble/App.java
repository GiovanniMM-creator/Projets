package td4.g63589.scrabble;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private static void display(Board board) {
        for (int i = 0; i < 15; i++) {
            System.out.println("+---".repeat(15) + "+");
            for (int j = 0; j < 15; j++) {
                Letter letter = board.get(i, j);
                if (letter != null) {
                    System.out.print("| " + letter.getLetter() + " ");
                } else {
                    System.out.print("|" + " . ");
                }
            }
            System.out.println("|");
        }
        System.out.println("+---".repeat(15) + "+");
    }

    private static void display(List<Letter> rack){
        System.out.println("Chevalet :");
        System.out.print("|");
        for(int i = 0; i < rack.size(); i++){
            System.out.print(" " + rack.get(i).getLetter() + " ");
            System.out.print("|");
        }
        System.out.println();
    }

    public static void run(Bag bag, Board board){
        boolean conditon = true;
        List<Letter> chevalet = bag.draw(7);
        while (conditon){
            display(board);
            display(chevalet);
            final Scanner in = new Scanner(System.in);
            System.out.println("Tu veux faire quel action maintenant ?");
            String action = in.nextLine();
            String[] commande = action.split("\\s+");
            if (commande[0].equals("quit")){
                conditon = false;
                System.out.println("MERCI POUR AVOIR JOUER.");
                System.out.println("BYE BYE!!");
            } else if (commande[0].equals("set")) {
                int row = Integer.parseInt(commande[1]);
                int col = Integer.parseInt(commande[2]);
                Direction d = commande[3].equals("h") ? Direction.HORIZONTAL : Direction.VERTICAL;
                int ind1 = Integer.parseInt(commande[4]);
                int ind2 = Integer.parseInt(commande[5]);

                List<Letter> extracted = new ArrayList<>(chevalet.subList(ind1, ind2));
                chevalet.removeAll(extracted);

                Letter[] letters = extracted.toArray(new Letter[0]);
                List<Letter> bag2 = new Bag().draw(letters.length);
                chevalet.addAll(bag2);

                board.setLetters(row, col, d, letters);
            } else {
                throw new IllegalArgumentException("Commande invalide !");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("SCRABBLE");
        Board board = new Board();
        Bag bag = new Bag();
        run(bag, board);
    }
}

