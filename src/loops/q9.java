package loops;
//count number of zeroes
public class q9 {
    public static void main(String[] args) {
        int n =120000002;
        int count = 0;
        while(n>0){
            int digit = n%10;
            if(digit==0){
                count++;
            }
            n = n/10;
        }
        System.out.println(count);
    }
}
