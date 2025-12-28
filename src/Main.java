import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Employee employee1 = new Employee(18, "Balek", true, "English", 24.2f);
        Student student1 = new Student(17, "Balym", true, "446885", 2.9f, "Kenzhemurat");
        System.out.println("Enter student name: ");
        student1.setName(input.nextLine());
        input.nextLine();
        System.out.println("Enter student age: ");
        student1.setAge(input.nextInt());
        input.nextLine();
        System.out.println("Enter student id: ");
        student1.setId(input.nextLine());
        input.nextLine();
        System.out.println("Enter student gpa: ");
        student1.setGpa(input.nextFloat());
        input.nextLine();
        System.out.println(student1.getName());
        System.out.println(student1.getAge());
        System.out.println(student1.getId());
        System.out.println(student1.getGpa());
        student1.greet();
        employee1.greet();

        Human human1 = new Student(
                17, "Balym", true, "446885", 2.9f, "Kenzhemurat"

        );
        Human human2 = new Employee(18, "Balek", true, "English", 24.2f);
        IStudy studyRef = student1;
        IWork workRef = employee1;
        studyRef.study();
        studyRef.sleep();
        workRef.work();
        workRef.drinkCoffee();
    }


}
