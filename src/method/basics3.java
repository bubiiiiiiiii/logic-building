package method;

public class basics3 {
    static int isEven(int a){
        return a%2;
    }
    public static void main(String[] args) {
          int result = isEven(9);
          if(result==0){
              System.out.println(true);
          }
          else{
              System.out.println(false);
          }
    }
}
