package practice;
//frequency of every element
public class eight {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3, 4};

        boolean[] visited = new boolean[arr.length];

        for(int i = 0; i < arr.length; i++) {

            // Skip elements already counted
            if(visited[i]) {
                continue;
            }

            int count = 1;

            // Compare current element with remaining elements
            for(int j = i + 1; j < arr.length; j++) {

                if(arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(arr[i] + " occurs " + count + " times");
        }
    }
}
