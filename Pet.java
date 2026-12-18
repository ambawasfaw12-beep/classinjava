public class Pet extends Animal {

    private boolean isPet;

    public Pet(String name, String eat, boolean isPet) {
        super(name, eat);
        this.isPet = isPet;
    }

    public boolean getIsPet() {
        return isPet;
    }

    public void animalWorld(){
        System.out.println("this is the pet world");
    }

    @Override
    public String toString() {
        return super.toString() + " IsPet " + isPet;
    }

}
