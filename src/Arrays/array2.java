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
    }
}
