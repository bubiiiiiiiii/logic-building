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

}
