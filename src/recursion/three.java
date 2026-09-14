package recursion;

public class three {
    public static void main(String[] args) {
        printNumbers(6);
    }

    static void printNumbers(int n) {
        if (n == 1) {
            return;
        }
        printNumbers(n - 1); //put this line here because we wanna print 2 4 6 not 6 4 2

        if (n % 2 == 0) {
            System.out.println(n);
        }
    }
}
