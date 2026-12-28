package practice;
//missing number
public class seven {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6};

        int n = arr.length + 1;

// Calculate expected sum
        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

// Calculate actual array sum
        for(int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

// Difference gives missing number
        int missing = expectedSum - actualSum;

        System.out.println(missing);
    }
}
