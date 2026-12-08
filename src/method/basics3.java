package method;

public class basics3 {
    static boolean isEven(int a){
        return a%2==0;  //a % 2 == 0 evaluates to either true or false
        //The method returns that boolean value directly
    }
    public static void main(String[] args) {
        System.out.println(isEven(9));
        System.out.println(isEven(8));  //this is actually one of the benefits of return type too
    }
}
