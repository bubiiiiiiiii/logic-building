package method;
//method overloading:same parameter name, different number of parameters(that oggy episode)qsssqss
public class basics5 {
    static void show(int a) {  //method name: show, parameter: a
        System.out.println(a);
    }

    static void show(int a, int b) {  //method name: show, parameter: a and b
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        show(5);
        show(5, 10);
    }

}  /*
//can this be called a valid method overload
static int calculate(int a) {
    return a * 2;
}

static double calculate(int a) {
    return a * 2.0;
}  */ //NO, WHY?? because for method to overload the list of parameter must differ(list of parameter not just the number of parameter)
//the return type of the method does not have anything to do with it

/* //is this a valid method overload??
//YES, WHY?? because as we can see the lit of parameter is different number is came but data type is different
static int calculate(int a, int b) {
    return a + b;
}

static int calculate(double a, double b) {
    return (int)(a + b);
}
 */
