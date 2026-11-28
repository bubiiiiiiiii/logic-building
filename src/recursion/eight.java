package recursion;
//reverse
public class eight {
    public static void main(String[] args) {
        int n = 123;
        int reverse = 0;
        for(; n>0; ){
            int digit = n%10;   //extract the last digit not remove just extract
            reverse = reverse*10 + digit;   //move the current number in reverse that's why reverse*10 and add the extracted digit
            n = n/10;   //remove the last digit
        }
        System.out.println(reverse);
    }  //three variables n stores the original number digit stores the extracted digit and reverse stores the reversed number
}
