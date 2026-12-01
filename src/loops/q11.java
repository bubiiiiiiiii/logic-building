package loops;
//check prime number
public class q11 {
    public static void main(String[] args) {
        int n =29;
        boolean isPrime = true;
        for(int i =2; i<n ; i++){  //we r starting from 2 because every number is divisible by 1
            // and stopping at i<n and not i<=n because every number is divisible by itself as well
            if(n%i==0){
                isPrime = false;
                System.out.println("number is not prime");
            }
        }
        System.out.println("number is prime");  //this gets printed regardless this is the issue
    }
}
