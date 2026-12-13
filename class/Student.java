public class Student {
    String name;
    int age; // bot called datafields or attribuite

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    } // this whole thing called constractor a spetina type of function that initailed
      // the data field

    void introduce() {
        System.out.println("I am " + name + ", " + age);
    }

    public static void main(String[] args) {
        Student student1 = new Student("abebe", 20);
        Student student2 = new Student("sara", 22);
        // 1, what the new Student("", ) do under the hood
        // allocates memory in the heap for a Student object big enough for it fields
        // 2, fills the field with default null for string 0 for int like what we see in
        // the array
        // 3, runs the constractor which serve the real value
        // 4, returns a reference to the object which s1 stores in the stack

        student1.introduce();
        student2.introduce();
    }
}
