//find factorial of a number
/*public class q3 {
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
}  */

//let's refine this one a bit after understanding recursion better

public class q3{
    public static void main(String[] args) {
        System.out.println(factorial(5));
    }

    static int factorial(int n){
        if(n==0||n==1){  //got 2 base cases
            return 1;
        }
        return n*factorial(n-1);
    }
}

