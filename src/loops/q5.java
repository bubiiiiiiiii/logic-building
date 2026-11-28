package loops;
//find occurrences of a  digit
public class q5 {
    public static void main(String[] args) {
        int n = 1223333444;
        int target = 3;
        int count = 0;
        for(;n>0;){
            int digit = 0;
            digit = n%10;
            if(digit==target){
                count++;
            }
            n = n/10;
        }
        System.out.println(count);
    }
}
