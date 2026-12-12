class Students {
    String name;
    int age;
    double score;
    static int count = 0;

    Students(String name, int age, double score) {
        this.name = name;
        this.age = age;
        this.score = score;
        count++;
    }

    void introduce() {
        System.out.println("I am " + name + ", " + age + " years old " + " Score " + score);
    }
}

public class Main {

    public static void main(String[] args) {

        Students [] list = new Students[3];
        //this will be null and b/c this is null
        System.out.println(list[0]);
        //this will become run time errro b/c we can't invoke thing for nothing
        list[0].introduce();

        Students student1 = new Students("yoseph", 20, 89.5);
        Students student2 = new Students("abebe", 22, 60.0);
        // Students student3 = new Students("kebede", 21, 90.5);
     //   Students student3 = student1;
       // student3.age = 30;

        Students student4 = new Students("yoseph", 20, 89.5);
    //    student4 =student1;
        System.out.println(student1.equals(student4));

        student1.introduce();
        student2.introduce();
        System.out.println(Students.count);
    //    student3.introduce();

    }

}
