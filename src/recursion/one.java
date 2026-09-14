package recursion;

public class one {
    public static void main(String[] args) {
        printNumbers(5);
    }
        static void printNumbers(int n) {

            if (n == 1) {  //base case
                System.out.println(1);
                return;
            }

            printNumbers(n - 1);  //recursive case

            System.out.println(n);
        }}


