package method;

/*Write a Java program that does the following:

Create a method called isEven that:

takes one integer as a parameter
returns true if the number is even
returns false if the number is odd

Then, inside main():

Create an integer variable num = 24
Call isEven(num)
Print the returned result. */

public class three {
    public static void main(String[] args) {
        int num = 24;
        boolean result = isEven(num);
        System.out.println(result);
    }
    public static boolean isEven(int num){
        if(num%2==0){
            return true;
        }else{
            return false;
        }
    }

}
