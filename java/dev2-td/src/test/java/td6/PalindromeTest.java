package td6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PalindromeTest {

    @Test
    void testPalindrome_valid() {
        int[] tab = {1, 2, 3, 2, 1};
        assertTrue(Palindrome.isPalindrome(tab)); // Appel direct de la méthode statique
    }

    @Test
    void testPalindrome_notPalindrome() {
        int[] tab = {1, 2, 3, 4};
        assertFalse(Palindrome.isPalindrome(tab)); // Correction de l’appel
    }

    @Test
    void testPalindrome_partialMatch() {
        int[] tab = {1, 2, 3, 4, 1};
        assertFalse(Palindrome.isPalindrome(tab)); // Correction de l’appel
    }
}
