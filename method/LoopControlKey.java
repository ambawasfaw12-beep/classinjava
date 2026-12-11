package method;
public class LoopControlKey {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 0; i <= 5; i++) {
            if (i == 3)
                continue;
            sum += i;
            System.out.println(i);
        }

        System.out.println(sum);
    }
}
