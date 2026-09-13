package method;
/*Write a method called:

countEven

It should:

take an int[] array as a parameter
count how many even numbers are in the array
return that count

In main():

int[] numbers = {3, 8, 11, 14, 20, 7};

Call your method and print the result. */
public class five {
    public static void main(String[] args) {
        int[] arr = {3,8,11,14,20,7};
        System.out.println(countEven(arr));
    }
    public static int countEven(int[] arr){
        int count = 0;
        for(int i=0;i<arr.length;i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }

            }
            return count;
        }}





