package array;
public class Arraysreversing {
    public static void main(String[] args) {

        //make array revers using onther array
         int normal[] = { 1, 2, 3, 4, 5, 6};
        int revers[] = new int[5];
        int j = 0;

        for (int i = normal.length -1; i >= 0; i--) {
            revers[j] = normal[i];
            j++;
        }

        for (int i : revers) {
            System.out.println(i);
        }

        //revere array with out using the secode array by using two pointer metthod
        
        for(int i = 0 ; i < normal.length/2; i++){
          int temp = normal[i];
          normal[i] = normal[(normal.length -1) -i];
          normal[(normal.length -1) -i] = temp;
        }

        for (int i : normal) {
            System.out.println(i);
        }
    }
}
