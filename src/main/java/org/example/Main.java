package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        System.out.print("Is female? (true/false): ");
        boolean isFemale = scanner.nextBoolean();

        Human human = new Human(age, name, isFemale);

        Employee employee = new Employee(30, "Dimash", false,
                "Developer", 500000);

        Student student = new Student(19, "Aisha", true,
                "AITU", 3.5f);


        System.out.println(human.getInfo());
        System.out.println(employee.getInfo());
        System.out.println("Company: " + Employee.companyName);
        System.out.println(student.getInfo());

        human.introduce();
        employee.introduce();
        student.introduce();


    }
}
