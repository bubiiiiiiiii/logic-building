package recursion;

public class two {
    public static void main(String[] args) {
        printDown(5);
    }
    static void printDown(int n){
        if(n==1) {
            System.out.println(1);
            return;
        }
        System.out.println(n);
        printDown(n-1);
    }
}
