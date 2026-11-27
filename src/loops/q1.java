package loops;
//testing loops knowledge
//Sum of digits
public class q1 {
    public static void main(String[] args) {
        int n = 12345;
        int sum = 0;
        for(int i=0; n>0; ){ //update section of the loop can be left empty
            int digit=n%10;  //extracts the last digit
            sum = sum+digit;
            n = n/10;  //removes the last digit
        }
        System.out.println(sum);
    }
}
