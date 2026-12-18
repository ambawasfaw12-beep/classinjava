public class Animal {
    private String name;
    private String eat;

    public Animal(String name, String eat) {
        this.name = name;
        this.eat = eat;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEat() {
        return eat;
    }

    public void setEat(String eat) {
        this.eat = eat;
    }

    public void animalWorld(){
        System.out.println("this is how mother nature do");
    }

    @Override
    public String toString() {
        return "Name " + name + " Eat " + eat;
    }
}
