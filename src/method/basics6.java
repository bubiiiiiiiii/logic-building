package method;
//scope in java
public class basics6 {

    //local variable: declared inside method
    static void greet() {
        int age = 20;  //age is a local variable  //a local variable must be initialized before we use it
        System.out.println(age);
    }  //It can be accessed inside greet(), but not directly inside another method.

    //instance variable: inside class outside method without static
    int age = 20;

    void showAge() {
        System.out.println(age);
    }  //age belongs to an object of the class.

    //static variable: inside class outside method with static
    static int count = 10;

    static void showCount() {
        System.out.println(count);
    }  //A static variable belongs to the class rather than an individual object.
    //static and instance variable can be used without initializing, they receive default values


    //quick tests: will the print statement print x and y
    static int x = 10;  //x is a static variable, so it can be accessed by both methods
    static void method1() {
        int y = 20;  //y is a local variable inside method1(). It cannot be accessed inside method2()
    }

    static void method2() {
        System.out.println(x);
        System.out.println(y);
    }
}
