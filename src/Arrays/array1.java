package Arrays;
import java.util.*;
//we're finally on arrays lets fking goooooooo!!
public class array1 {
    public static void main(String[] args) {
        //imagine we need to store the marks of 5 students without arrays
        int mark1 = 85;
        int mark2 = 90;
        int mark3 = 76;
        int mark4 = 88;
        int mark5 = 95;
        //with array
        int[] marks = {85, 90, 76, 88, 95};
        //declaring an array
        //two ways
        //1st: declare and initialize together
        int[] numbers = {10, 20, 30, 40, 50};
        //2nd:declare first assign values later
        int[] num = new int[5];
        //int[] means we're creating an integer array.
        //numbers is the array name.
        //new int[5] creates space for 5 integers.
        //we can assign values individually
        num[0] = 10;
        num[1] = 20;
        num[2] = 30;
        num[3] = 40;
        num[4] = 50;
        //accessing an element
        System.out.println(numbers[2]);
        //modifying an element
        numbers[2] = 100;

        //Java provides a built-in property called .length to find the number of elements in an array.
        int[] arr = {5, 10, 15, 20};
        System.out.println(arr.length);

        //what will the below line print??
        int[] n = {2, 4, 6, 8, 10, 12};
        System.out.println(n[n.length - 1]);  //output: 12 it won't print 5 because here we're accessing the value on that index
        //length gives the number that is 6 length-1 won't give 5 it gives the value at index 5
        System.out.println(n.length-1);  //this gives length - 1

        //traversing an array
        int[] a = {23,65,76,34};
        for(int i = 0; i<=a.length-1; i++){
            System.out.print(a[i] + " ");
        }

        //reverse an array
        int[] b = {12,54,34,76};
        for(int i=b.length-1; i>=0; i--){
            System.out.print(b[i] + " ");
        }

        //sum of array  //let's find average of this too
        int[] c = {12,43,45,65};
        float sum = 0;  //just need to make the sum as float to get the exact decimal values in average rest is unnecessary
        float avg = 0;  //converted in float to get decimal value
        for(int i = 0; i<c.length;i++){
          //  System.out.println(c[i] + sum);//this is wrong it prints sum + element currently at i separately not the total sum
            sum = sum + c[i];  //correct way

        }
        avg = sum/c.length;  //do not need to necessarily keep the average inside
        System.out.println(sum);
        System.out.println(avg);

        //find the largest
        int[] d = {32,23,54,34,65,12};
        int large = d[0];
        for(int i=0; i<d.length;i++){
           if(d[i]> large){
               large = d[i];
           }
        }
        System.out.println(large);


        //find smallest
        int[] e = {23,43,12,2,54};
        int smallest = e[0];
        for(int i=0;i<e.length;i++){
            if(e[i]<smallest){
                smallest = e[i];
            }
        }
        System.out.println(smallest);

        //counting even and odd numbers in an array
        int[] f = {12, 7, 8, 15, 20, 3, 11,4};
        int even = 0;
        int odd = 0;
        for(int i = 0; i<f.length; i++){
            if(f[i]%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println(even);
        System.out.println(odd);

        //searching a number
        int[] g = {10, 25, 30, 45, 50};
        int target = 25;
        boolean found = false;
        for(int i = 0; i<g.length; i++){
            if(g[i]==target){
                found = true;
                System.out.println("target found at" + " " + i);
            }
            //if not found then??
            /*else{ //but there is a problem with this approach.what??
                //even if the target is found the else statement still gets printed 4 times
                System.out.println("target not found");
            }  */ //so we will use a boolean
        }
        if(found == false){
            System.out.println("target not found");
        }


        //count occurrence
        int[] h = {10, 20, 10, 30, 10, 40, 20};
        int t = 10;
        int countt = 0;
        for (int j : h) {
            if (j == t) {
                countt++;
            }
        }
        System.out.println(countt);




        //distinct second largest
        //lets take an example to see what distinct means
        //int[] ii = {23,32,34,64,54,65,63,36};
        int[] ii = {10,10,8}; //here if we were not talking about distinct second largest would be 10 but now it is 8
        int largest = Integer.MIN_VALUE; //this is to consider the negative numbers as well
        int second_largest = Integer.MIN_VALUE;
        for(int i = 0;i<ii.length; i++){
            if(ii[i]>largest){
                second_largest = largest;
                largest = ii[i];
            }else if(ii[i]<largest && ii[i]>second_largest){  //this is to handle elements smaller than largest but greater than second largest
                second_largest = ii[i];
            }
        }
        System.out.println(second_largest);


        //second smallest
        int[] j = {12,43,23,65,34,56};
        int small = Integer.MAX_VALUE;
        int second_small = Integer.MAX_VALUE;
        for(int i = 0; i<j.length; i++){
            if(j[i]<small){
                second_small = small;
                small = j[i];
            }else if(j[i]>small && j[i]<second_small){
                second_small = j[i];
            }
        }
        System.out.println(second_small);


        //reverse an array(not just print backwards actually reverse the array)
        int[] k = {10,20,30,40,50};
        int start = 0; //pointer 1  //it is a pointer representing index 0 not an array value that is why it is taken as 0 and not k[0]
        int end = k.length - 1;  //pointer 2
        while(start<end){
          int temp = k[start];  //this is  swapping the pointers not the actual array values
          k[start] = k[end];  //now this swaps the actual values
          k[end] = temp;
          start++;  //moves pointer forward
          end--;  //moves pointer backwards
        }
        //System.out.println();  this does not do shit we need to write a for loop to print the reversed array
        for(int i = 0; i<k.length; i++){
            System.out.print(k[i] + " ");
        }

        //
        int[] l = {2, 4, 6, 8};

        for(int i = 0; i < l.length; i++) {
            l[i] = l[i] + i;
        }

        for(int i = 0; i < l.length; i++) {
            System.out.print(l[i] + " ");
        }

        //
        int[] m = {3, 6, 9, 12, 15};

        for(int i = 0; i < m.length; i++) {
            if(i % 2 == 0) {  //now something to note here we're dividing index number by 2 not the value at that index so we will only change values at 0 2 4
                m[i] = m[i] * 2;
            }
        }

        System.out.println(Arrays.toString(m));


        //
        int[] nn = {5, 10, 15, 20, 25};

        for(int i = 0; i < nn.length / 2; i++) {
            int temp = nn[i];
            nn[i] = nn[nn.length - 1 - i];
            nn[nn.length - 1 - i] = temp;
        }

        System.out.println(Arrays.toString(nn));


        //duplicate
        int[] o = {2,4,2,6,4,8};
        boolean duplicate = false;
        for(int i = 1; i<o.length; i++){
            for(int z = 0; z<i; z++){  //here we have taken z<i and not z<o.length
                //because z<i checks only the previous(elements in the back) and do not look at the elements ahead
                //and for to know if an element has appeared or not we do not need to look forward
            if(o[i]==o[i-1]){
              duplicate = true;
              break;
            }
        }
            if(!duplicate){
                System.out.print(o[i] + " ");


                //print only duplicate elements

            }
    }

}}
