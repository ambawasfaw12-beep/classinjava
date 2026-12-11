import java.util.Scanner;

public class Score {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int scores [] = new int[5];

        int revers [] = {1, 2, 3, 4, 5};

        // for (int i = 0; i < scores.length; i++) {
        // System.out.println("Enter score");
        // scores[i] = scanner.nextInt();
        // }

(int i = 0; i < revers.length; i++){
    int temp;
    temp = revers[i];
    revers[i] = revers[i+1];
    revers[i+1] = temp;
}

for (int i : revers) {
    System.out.println(i);
}


        // for (int i : revers) {
        // System.out.println(i);
        // }

        // int sum = 0;
        // double average;
        // int min = scores[0];
        // int max = scores[0];
        // for (int i : scores) {

        // if(i >= max){
        // max = i;
        // }

        // if(i <= min){
        // min = i;
        // }
        // sum += i;
        // }
        // average = (double) sum / scores.length;
        // System.out.println("sum" + sum + "avarage" + average + "min" + min + "max" +
        // max);
        // scanner.close();

    }
}
