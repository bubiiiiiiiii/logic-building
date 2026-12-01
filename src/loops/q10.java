package loops;
//find second-largest digit
public class q10 {
    public static void main(String[] args) {
        int n = 1432;
        int largest = -1;
        int secondLargest = -1;
        int temp = n; //to create a copy of our original number for the second loop
        while(n>0){
            int digit = n%10;
            if(digit>largest){
                largest = digit;
            }
            n = n/10;
        }

        while(temp>0){
            int digit = temp%10;
            if(digit<largest&& digit>secondLargest){
                secondLargest = digit;
            }
            temp = temp/10;
        }

        System.out.println(secondLargest);

     /*   while (n>0) {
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

    }  */
    }}

