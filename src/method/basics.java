package method;
//starting methods
//it is easy imagine u want to greet someone daily instead of writing 'hello' on a daily basis i can just create a method and call it whenever i want.
//method has: declaration, body, and execution or call
public class basics {
   /* static void greet(){  //method  declaration
        System.out.println("Hello");//method body  */
    //a method can accept multiple parameters
   static void greet(String name, String compliment) {
       System.out.println("hello" + " " + name + " " + compliment);  //now it is a small message but this could be also a long message and writing it could be time wasting
   }
       public static void main(String[] args) {
           greet("bhoomi", "gorgeous"); //calling the method
           greet("naman", "handsome");// complimenting different genders differently
       }
   }

    //now let us say i want to greet people individually keeping the message same just change the name
    //i can also pass parameters to the method
    //ok so the variable inside the brackets of a method r parameters and the actual values passed r arguments




