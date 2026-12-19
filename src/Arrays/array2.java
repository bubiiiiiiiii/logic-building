package Arrays;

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
    }
}
