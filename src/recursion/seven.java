package recursion;

public class seven {
    public static void main(String[] args) {
        //  System.out.println(countDigits(34567800));

        int n = 1234500;
        int count = 0;
        for (int i = 0; n > 0; n = n / 10) { //this is the corrected version of the for loop
            // here we r updating n thats why n/10
            // but we need to assign that new updated n value cuz n/10 only gives the result we need to assign that result back to n thats why n= n/10
            count++;
        }
        System.out.println(count);

   /* static int countDigits(int n){
        if(n==0){
            return 0;
        }

        return 1+countDigits(n/10); //same as sum question but instead of return n + something we're doing return 1 + something
    } */
    }
}
