//find factorial of a number
public class q3 {
    public static void main(String[] args) {
        int b = factorial(5);
        System.out.println(b);
    }
    static int factorial(int n){
        if(n==1){
            return 1;
        }
        return n*factorial(n-1);
    }
}
