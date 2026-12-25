package practice;

public class four {
    public static void main(String[] args) {
        //find the maximum difference
        int[] arr = {2, 3, 10, 6, 4, 8, 1};

        int min = arr[0];
        int maxDifference = Integer.MIN_VALUE;

        for(int i = 1; i < arr.length; i++) {

            int difference = arr[i] - min;

            if(difference > maxDifference) {
                maxDifference = difference;
            }

            if(arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println(maxDifference);
    }
}
