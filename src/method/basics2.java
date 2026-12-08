package method;

public class basics2 {
    //returning vs printing
   /*static void sum(int a, int b){ //notice here return type is void means not returning a value
        System.out.println(a+b);
    }
    public static void main(String[] args) {
          sum(2,4);  */
      /* static int sum(int a, int b){
           return a+b;  //here we're returning a value everytime a method is called it does not simply display the answer
       }
    public static void main(String[] args) {
           int result = sum(3,4);  //method is called here and another variable result stores the arguments
        System.out.println(result);  //then this displays the result
    }  //flow for return in methods
    //1 method is created with parameters and a return type
    //2 when sum(3,4) is called the method is called
    //3 a receives 3 and b receives 4
    //4 return a+b calculates the result and sends it back to result
    //5 result variable stores the calculated value and prints it
}  */
    /* static int sum(int a,int b){
         return a +b;
     }

    public static void main(String[] args) {
        int result = sum(4,5);
        int square = result*result;
        int doubled = result*2;
        System.out.println(result);
        System.out.println(square);
        System.out.println(doubled);
    }
}  */
//return-type methods let us use the result in further calculations instead of just displaying it.


//for the same calculation if i was using print instead of return it would look something like this
static void sum(int a , int b){
    System.out.println(a+b);
}
static void square(int a){
    System.out.println(a*a);
}
static void doubled(int a){
    System.out.println(a*2);
}

    public static void main(String[] args) {
        sum(8, 9);
        square(3);
        doubled(6);
    }}  //notice how i have to use 3 different methods here that is what return saves us from

