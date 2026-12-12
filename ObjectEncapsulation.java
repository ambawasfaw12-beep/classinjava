// //Encapsulation and the Object methods
// /**
//  * 
//  * a class shoud guard it own data so it can never be put into a noseense state
//  * private and encapsulation
//  */

// class Student {
//     private String name;
//     private int age;

//     public Student(String name, int age) {
//         this.name = name;
//         this.age = age;
//     }

//     public int getAge() {
//         return age;
//     }

//     public String getName() {
//         return name;
//     }

//     public void setAge(int age) {
//         if (age < 0 || age > 120) {
//             System.out.println("Invalid age");
//             return;
//         }
//         this.age = age;
//     }

//     public static void main(String[] args) {
//           Student student = new Student("yoseph", 20);
//           student.age = 1;
//     }
// }

// public class ObjectEncapsulation {
//     // public static void main(String[] args) {
//     //     Student student = new Student("yoseph", 20);

//     //    student.getAge();
//     //    student.setAge(15);
//     //    student.getName();
//     // }
// }
