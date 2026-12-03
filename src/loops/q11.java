package loops;
//check prime number
public class q11 {
    public static void main(String[] args) {
        int n =29;
        boolean isPrime = true;
        if(n<=1){  //special case
            isPrime = false;
        }
        for(int i =2; i<n ; i++){  //we r starting from 2 because every number is divisible by 1
            // and stopping at i<n and not i<=n because every number is divisible by itself as well
           if(n%i==0){
               isPrime = false;
           }
        }
        if(isPrime) {
            System.out.println("number is prime");
        }else{
            System.out.println("number is not prime");
        }  //so currently its checking from 2 to every number up to n-1 for divisibility
           //we do not really want that so we will optimize it
    }
}
