package td6;

public class Palindrome {
    public static boolean isPalindrome(int[] tab) {
        for(int i = 0; i < tab.length / 2; i++) { // Parcourir uniquement la moitié du tableau
            if (tab[i] != tab[tab.length - 1 - i]) {
                return false; // Dès qu'on trouve une différence, ce n'est pas un palindrome
            }
        }
        return true; // Si aucune différence n'est trouvée, c'est un palindrome
    }
}
