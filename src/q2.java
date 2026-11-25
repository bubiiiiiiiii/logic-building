//check if a number is a prime number
public class q2 {
    public static void main(String[] args) {
        int a = 2;
        boolean isPrime = true;
        if(a<=1){
            isPrime = false;
        }else{
        for(int i=2; i<a; i++){ //this solves the previous problem where we were only dividing till 2
            //here it divides with all number up until our given variable
            if(a%i==0){
                isPrime = false;
            }
        }
    }
        if(isPrime){
            System.out.println("variable is a prime number");
        }else{
            System.out.println("is not a prime number");
        }
}}