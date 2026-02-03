package td6;

public class Tuto1 {
    public static void main(String[] args) {
        int n1 = 10;
        int n2 = 21;
        int res;
        if (n1 % 2 == n2 % 2) {
            res = n2 * n1;
        } else {
            res = n2 - n1 + 1;
        }
        System.out.println(res);
    }
}

