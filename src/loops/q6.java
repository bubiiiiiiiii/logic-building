package loops;
//find smallest
public class q6 {
    public static void main(String[] args) {
        int n = 4552156;
        int digit =0;
        int smallest = 9;  //for comparison

        while(n>0){
          digit = n%10;
          if(digit<smallest){
              smallest = digit;
          }
          n = n/10;
        }
        System.out.println(smallest);
    }
}
