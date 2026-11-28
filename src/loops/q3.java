package loops;
//check even or odd
public class q3 {
    public static void main(String[] args) {
        int n = 1234567;
        int even = 0;
        int odd = 0;
        int digit=0;
        for(;n>0;){
            digit = n%10;
            if(digit%2==0){
                even++;
            }else{
                odd++;
            }
            n = n/10;
        }
        System.out.println(even);
        System.out.println(odd);  //did this in one go
    }
}
