public class MainClass {

    public static void main(String[] args) {
        Pet pet = new Pet("sprikle", "meat", true);
        Animal animal = new Pet("sprikle", "meat", true);

        // pet.setName("scube");
        // System.out.println(pet);
        System.out.println(animal instanceof Pet);

        Pet pet2 = (Pet) animal;
        pet2.getIsPet();

    }
}