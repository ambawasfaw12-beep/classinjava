import java.util.ArrayList;

public class ArrayListInJava {

    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();

        name.add("alemu");
        name.add("kelemu");
        name.add("belete");

        System.out.println(name);
        System.out.println(name.get(0));
        System.out.println(name.remove(2));
        System.out.println(name.size());
    }

}
