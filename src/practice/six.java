package practice;
//remove duplicates
public class six {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4, 5};

        int j = 0;

        for(int i = 1; i < arr.length; i++) {

            // Compare current element with the last unique element
            if(arr[i] != arr[j]) {

                j++;

                // Store the new unique element
                arr[j] = arr[i];
            }
        }

// Print unique elements
        for(int i = 0; i <= j; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
