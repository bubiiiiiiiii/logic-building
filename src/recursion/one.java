package recursion;

public class one {
    public static void main(String[] args) {
        printNumbers(5);
    }
        static void printNumbers(int n) {

            if (n == 0) {  //base case  //changed base case from 1 to 0
               // System.out.println(1);  //dont need this line
                return;
            }

            printNumbers(n - 1);  //recursive case

            System.out.println(n);
        }}


