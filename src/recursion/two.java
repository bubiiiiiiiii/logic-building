package recursion;

public class two {
    public static void main(String[] args) {
        printDown(5);
    }
    static void printDown(int n){
        if(n==0) {  //made base case n==0 instead of 1
            return;   //removed sout(1) from here
        }
        System.out.println(n);
        printDown(n-1);
    }
}
