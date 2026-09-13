package method;

public class one {
    public static void main(String[] args) {
        int a = 5;

        System.out.println(change(a));
        System.out.println(a);
    }


            static int change(int x) {
                x = x + 10;
                return x;
            }

        } //output:15 5


