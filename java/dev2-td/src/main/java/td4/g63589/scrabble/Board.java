package td4.g63589.scrabble;

import java.util.List;

public class Board {
    private Letter[][] squares;

    /**
     * Constructeur de la classe Board.
     * Initialise un plateau de jeu Scrabble de 15x15 cases.
     */

    public Board() {
        this.squares = new Letter[15][15];
    }

    /**
     * Récupère la lettre à une position donnée sur le plateau.
     * @param row Ligne de la case.
     * @param col Colonne de la case.
     * @return La lettre à cette position ou null si la case est vide.
     * @throws IllegalArgumentException Si les coordonnées sont hors limites.
     */

    public Letter get(int row, int col){
        if ((row >= 15)||(col >= 15)||(row < 0)||(col < 0)){
            throw new IllegalArgumentException("tu as depassé le tableau");
        }
        return this.squares[row][col];
    }

    /**
     * Place une série de lettres sur le plateau dans une direction donnée.
     * @param row Ligne de départ.
     * @param col Colonne de départ.
     * @param d Direction du placement (HORIZONTAL ou VERTICAL).
     * @param letters Tableau de lettres à placer.
     * @throws IllegalArgumentException Si les lettres sortent du plateau ou si une case est déjà occupée.
     */

    public void setLetters(int row, int col, Direction d, Letter[] letters){
        if ((row >= 15)||(col >= 15)||(row < 0)||(col < 0)) {
            throw new IllegalArgumentException("Position hors limites");
        }
        for (int i = 0; i < letters.length; i++) {
            if (d == Direction.HORIZONTAL) {
                if (col + i >= 15 || squares[row][col + i] != null) {
                    throw new IllegalArgumentException("Placement invalide");
                }
                squares[row][col + i] = letters[i];
            } else { // Direction.VERTICAL
                if (row + i >= 15 || squares[row + i][col] != null) {
                    throw new IllegalArgumentException("Placement invalide");
                }
                squares[row + i][col] = letters[i];
            }
        }

    }
}
