class Generic<T, G> {
    private T name;
    private G age;

    Generic(T name) {
        this.name = name;
    }

    Generic(T name, G age) {
        this(name);
        this.age = age;
    }

    public void  getItem() {
       System.out.println(name);
       System.out.println(age);
    }
}

public class MainGeneric {

    public static void main(String[] args) {

        Generic<String, Integer> name = new Generic<>("yoseph");

        Generic<String, Integer> age = new Generic<>("alemu", 20);

        name.getItem();
        age.getItem();

    }
}
