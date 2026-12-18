class Generic<T> {
    private T item;

    Generic(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

public class MainGeneric {

    public static void main(String[] args) {
        Generic<String> name = new Generic<String>("yoseph");

        Generic<Integer> age = new Generic<Integer>(20);

        Generic<Double> cgpa = new Generic<Double>(3.5);

        System.out.println(name.getItem());
        System.out.println(age.getItem());
        System.out.println(cgpa.getItem());

    }
}
