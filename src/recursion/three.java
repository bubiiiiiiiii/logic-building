package recursion;

public class three {
    public static void main(String[] args) {
        printNumbers(6);
    }

    static void printNumbers(int n) {
        if (n == 1) {
            System.out.println(2);
            return;
        }
        if (n % 2 == 0) {
            System.out.println(n);
            printNumbers(n - 1);//if i do it like this if will only check the condition for 6 and then
            //stops printing recursion ends.
        }
    }
}
