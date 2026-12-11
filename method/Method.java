package method;
public class Method {

    static int add(int a, int b) {
        return a + b;
    }

    //it will call it sull and it just hang there
    static void boom() {
    boom();
    }

    static int change(int x) {
        return x = 90;
    }

    public static void main(String[] args) {

        int n = 5;
        n = change(n);
        System.out.println(n);
        boom();

        int result = add(4, 5);
        System.out.println(result);
    }
}