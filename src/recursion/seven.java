package recursion;

public class seven {
    public static void main(String[] args) {
        System.out.println(countDigits(34567800));
    }

    static int countDigits(int n){
        if(n==0){
            return 0;
        }

        return 1+countDigits(n/10); //same as sum question but instead of return n + something we're doing return 1 + something
    }
}
