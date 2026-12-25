package practice;

public class one {
    public static void main(String[] args) {
        //find third-largest distinct element
        int[] arr = {12, 35, 1, 10, 34, 1};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++) {

            // Skip duplicate elements
            if(arr[i] == first || arr[i] == second || arr[i] == third) {
                continue;
            }

            if(arr[i] > first) {
                third = second;
                second = first;
                first = arr[i];
            }
            else if(arr[i] > second) {
                third = second;
                second = arr[i];
            }
            else if(arr[i] > third) {
                third = arr[i];
            }
        }

        System.out.println(third);
    }
}
