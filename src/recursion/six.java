package recursion;

public class six {
    public static void main(String[] args) {
        System.out.println(power(5,2));
    }

    static int power(int a, int n){
        if(n==0){
            return 1;
        }
        return a*power(a,n-1);
    }
}
