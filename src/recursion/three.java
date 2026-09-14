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
        }
            printNumbers(n - 1);//so we took the recursive case outside of the if condition so
        //even if the condition is false the recursion moves forward and doesnt stop.

    }
}
