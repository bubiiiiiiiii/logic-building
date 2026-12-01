package loops;
//find sum of even and odd digits separately
public class q8 {
    public static void main(String[] args) {
        int n = 123456;
        int digit = 0;
        int evenSum = 0;
        int oddSum = 0;

        while(n>0){
            digit = n%10;
            if(digit%2==0){
                evenSum = evenSum + digit;
            }else{
                oddSum = oddSum + digit;
            }
            n = n/10;
        }
        System.out.println(evenSum);
        System.out.println(oddSum);
    }
}
