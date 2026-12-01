package loops;
//find second-largest digit
public class q10 {
    public static void main(String[] args) {
     int n = 1254;
     int largest=-1;
     int secondLargest=-1;
        while (n>0) {
            int digit = n%10;
            if(digit>largest){
                secondLargest = largest;
                largest = digit;
            }else if(digit<largest&&digit>secondLargest){
                secondLargest = digit;
            }
            n=n/10;
            }
        System.out.println(secondLargest);
     }

    }

