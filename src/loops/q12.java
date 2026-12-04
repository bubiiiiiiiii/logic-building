package loops;
//printing pattern
public class q12 {
    public static void main(String[] args) {
          for(int i=1;i<=4;i++){
              for(int j = 1; j<=i; j++){
                  System.out.print("* ");  //println was making the stars to print in a vertical line instead of  HORIZONTAL ONE
              }                             //so we changed it to print instead of println
              System.out.println(" ");
          }
    }
}
