package recursion;

public class seven {
    public static void main(String[] args) {
      //  System.out.println(countDigits(34567800));

      int n = 12345;
      int count = 0;
      while(n>0){
          count++;
          n = n/10;
      }
        System.out.println(count);  //still a dumb way but we don't need to use two variables we can just use count
      //  System.out.println();

    }

   /* static int countDigits(int n){
        if(n==0){
            return 0;
        }

        return 1+countDigits(n/10); //same as sum question but instead of return n + something we're doing return 1 + something
    } */

}
