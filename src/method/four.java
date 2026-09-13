package method;
/*Write a method called:

findMaximum

It should:

take two integers as parameters
return the larger number
if both numbers are equal, return that number

In main():

int a = 17;
int b = 29;  */
public class four {
    public static void main(String[] args) {

        System.out.println("the larger number is:" + findMaximum(17,29));
    }
    public static int findMaximum(int a, int b){
        if(a>b){
            return a;
        }else{
            return b;
        }
    }
}
