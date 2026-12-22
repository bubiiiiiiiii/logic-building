package Arrays;
import java.util.*;

import static java.nio.file.Files.size;

public class array2 {
    public static void main(String[] args) {
        //print only duplicate elements
        int[] arr = {5, 2, 8, 2, 5, 9, 8};

        for(int i = 0; i<arr.length; i++){
            boolean beforeAppeared = false;
            boolean duplicate = false;
            for(int j = 0; j<i; j++){
                if(arr[i]==arr[j]){
                    beforeAppeared = true;
                    break;
                }
            }
            if(!beforeAppeared){
                for(int j = 0; j<arr.length; j++){
                    if(arr[i]==arr[j]){
                    duplicate = true;
                    break;
                }}
            }
            if(duplicate){
                System.out.print(arr[i] + " ");
            }
        }


        //find missing number
        int[] a = {1,2,3,5,6};
        int sum = 0;
        int expected = 21;
        int difference = 0;  //the idea here is to find the sum and the expected sum(already known) subtract them to get our missing number
        for(int i = 0; i<a.length; i++){
            sum += a[i];
        }
        difference = expected - sum;
        System.out.println(difference);


        //find missing number: we do not know the expected sum here
     /*   Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of elements: ");  //this entire logic is just for taking input from user rn
        int size = sc.nextInt();
        int[] b = new int[size];
        int summ = 0;
        int expect;
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < b.length; i++) {
            b[i] = sc.nextInt();
        }
        System.out.println("array:" + Arrays.toString(b));

        for(int i= 0; i<b.length; i++){  //calculates our actual sum
            summ += b[i];
        }
        System.out.println(summ);
        //now mathematically the formula for n natural numbers is
        //n(n+1)/2
        //but first of all we do not have n here we have size here
        //also we have 1 number missing here so
        //n here become size + 1 cuz 1 number is missing
        //so our final formula for this problem becomes
        //size+1(size+1+1)/2
        //or (size+1)(size+2)/2
        expect = (size+1)*(size+2)/2;
        int diff = expect-summ;
        System.out.println(diff);

*/
        //move zeroes to the end
        //this is called the two pointer technique
        //i traverses the array and j tells where to place the next element
        int[] c = {0, 5, 0, 3, 8, 0, 2};
        int j = 0;
        for(int i = 0; i<c.length; i++){ //checks for non-zero element and place them at front using pointer j
            if(c[i]!=0){
                c[j]=c[i];
                j++;
            }
        }
        while(j<c.length){//fills the remaining positions with 0
            c[j]=0;
            j++;
        }
        System.out.println(Arrays.toString(c));  //prints output in an array format


        //rotate array right by 1
        int[] d = {1,2,3,4,5};
        int temp = d[d.length - 1];  //this temporarily stores our last element
        for(int i = d.length-1; i>0; i--){  //we're moving backwards because if we move forward lose the original value by overwriting it before using it
            //{1,1,1,1,1} this would be the output if we moved forward
            //but since we're moving backwards now we have: {1,1,2,3,4}
            //now we have moved the elements forward by one without overwriting them we can place lat element on the 0 index
            d[i]=d[i-1];
        }
        d[0] = temp;//this puts the last element(5 in this case) at the 0 index

        System.out.println(Arrays.toString(d));  //gives a structured array also do not need to use for loop


        //rotate to left by 1
        int[] e = {1,2,3,4,5};
        int t = e[0];
        for(int i = 0; i<e.length-1;i++){  //we move forward in left rotation
            e[i]  = e[i+1];  //index 0 stores value of index 1 and so on
            //till here output would be {2,3,4,5,5}
        }
        e[e.length-1] = t;
        System.out.println(Arrays.toString(e));


        //rotate by k positions
        int[] f = {1,2,3,4,5,6,7};
        int k = 3;
        int t1 = f[f.length-3];
        int t2 = f[f.length-2];
        int t3 = f[f.length-1];
        for(int i = f.length-1; i>=k;i--){ //but if we start from length-1 and go till 0 we will get negative values
            //that is why we will keep the condition >= k
            //f[i]=f[i-1];//this gives [5,6,7,4,5,6] elements at first r right but this is not the right output
            //we want to shift by 3 not 1 so instead of 1 we will use 3
            f[i] = f[i-3];
        }
        f[0]=t1;
        f[1]=t2;
        f[2]=t3;
        System.out.println(Arrays.toString(f));



        //check is an array is sorted or not
        int[] g = {2,3,4,5,6};
        boolean sorted = true;
        for(int i = 1; i<g.length; i++){
            if(g[i-1]>g[i]){
                sorted = false;
                break;
            }
        }
        if(sorted) {
            System.out.println("array is sorted");
        }else{
        System.out.println("array is not sorted");
        }


        //second largest without sorted
        int[] h = {12,32,34,31,65,56};
        int largest = Integer.MIN_VALUE;  //should always initialize with minvalue cuz it checks for negative numbers as well
        int second_largest = Integer.MIN_VALUE;
        for(int i = 0; i<h.length; i++){
            if(h[i]> largest){
                second_largest = largest;
                largest = h[i];
            }else if(h[i]<largest && h[i]>second_largest){ //should always have this condition as well in case our current element is smaller than largest but greater than second largest
                second_largest = h[i];
            }
        }
        System.out.println(second_largest);



        //remove duplicates
                int[] z = {2,2,3,4,4,5,6};
                int y = 1;
                for(int i =1; i<arr.length; i++){
                    if(arr[i]!=arr[i-1]){
                        arr[j] = arr[i];
                        y++;
                    }
                }
                System.out.println(y);
                System.out.println(Arrays.toString(z));
            }
        }

