package loops;
// check palindrome
public class q7 {
    public static void main(String[] args) {
        int n = 132231;
        //we have two ways of doing this
        //1st:make two variables one store original other store reversed number
        //reverse the original number using our previous reverse logic
        //if original number == reversed number its a palindrome
        int original = n;
        int digit = 0;
        int reversed = 0;
        while(n>0){
            digit = n%10;
            reversed = reversed*10 + digit;
            n = n/10;
        }
        if(original==reversed){
            System.out.println("number is a palindrome");
        }else {
            System.out.println("number is not a palindrome");

        }
    }
}
