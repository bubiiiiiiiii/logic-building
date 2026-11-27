package recursion;

public class seven {
    public static void main(String[] args) {
      //  System.out.println(countDigits(34567800));

        int n = 1234;
        int count = 0;
        for(int i=0; n>0;i++){
            count++;
            n=n/10;  // this is how i would solve the question if i was dumb
            System.out.println(count);
        }
      //  System.out.println();

    }

   /* static int countDigits(int n){
        if(n==0){
            return 0;
        }

        return 1+countDigits(n/10); //same as sum question but instead of return n + something we're doing return 1 + something
    } */

}
