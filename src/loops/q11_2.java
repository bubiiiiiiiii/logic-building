package loops;
//optimized way
public class q11_2 {
    public static void main(String[] args) {
        int n = 29;
        boolean isPrime = true;
        if(n<=1){
            isPrime = false;
        }
        for(int i = 2; i*i<=n; i++){  //i*i checks for 2*2, 3*3 and so on instead of checking every number from 1 to n-1 individually
            //and hence reduce the number of iteration
            if(n%i==0){
              isPrime = false;
              break;  //this is another improvement i did
                //once a divisor is found we dont have to look for any other divisor we can break the loop right there
                //because it would mean the number is not prime
            }
        }
        if(isPrime){
            System.out.println("number is prime");
        }else{
            System.out.println("number is not prime");
        }
    }
}
