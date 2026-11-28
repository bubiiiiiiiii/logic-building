package loops;
//find largest
public class q4 {
    public static void main(String[] args) {
        int n = 1789887;
        int largest =0;
        int digit=0;
        for(;n>0;){
            digit = n%10;  //extract
            if(digit>largest){  //compare
                largest = digit;
            }
            n = n/10;  //remove
        }
        System.out.println(largest);
    }
}
