package method;

public class two {
    public static void main(String[] args) {
        int a = 10;

        test(a);

        System.out.println(a);
    }
    static void test(int x) {
        x = 20;
    }

}   //output:10(java is pass by value)

