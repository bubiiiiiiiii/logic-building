package method;

public class basics2 {
    //returning vs printing
   /*static void sum(int a, int b){ //notice here return type is void means not returning a value
        System.out.println(a+b);
    }
    public static void main(String[] args) {
          sum(2,4);  */
       static int sum(int a, int b){
           return a+b;  //here we're returning a value everytime a method is called it does not simply display the answer
       }
    public static void main(String[] args) {
           int result = sum(3,4);  //method is called here and another variable result stores the arguments
        System.out.println(result);  //then this displays the result
    }
}
