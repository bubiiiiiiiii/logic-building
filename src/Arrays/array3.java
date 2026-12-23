package Arrays;
//starting 2d array now
import java.util.*;
public class array3 {
    //2d array stores elements in rows and columns
    //can be directly initialized: int[][] arr = {{1,2,3},{4,5,6}};
    //or can specified dimension only and initialized later: int[][] arr = new int[2][3];
    public static void main(String[] args) {
       //traversing a 2d array
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                //System.out.println(Arrays.toString(arr[i]));  //so we can not use this here because this prints an entire row as a string.
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }


        //taking user input
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of rows:");
        int rows = sc.nextInt();

        System.out.println("Enter number of columns:");
        int cols = sc.nextInt();

        int[][] a = new int[rows][cols];

        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[i].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }
}
