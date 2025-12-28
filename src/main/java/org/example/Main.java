package org.example;

public class Main {
    public static void main(String[] args) {
        Human employee = new Employee(30, "Dimash", false,
                "Developer", 500000);

        Student student = new Student(19, "Aisha", true,
                "AITU",3.5);
        Istudy student1= new Student(20, "Dana", true, "AITU",3.2);

        employee.introduce();
        System.out.println(employee.getInfo());

        student1.study();
        System.out.println(student1.getUniversity());

        student.showGpa();
        System.out.println(student.getInfo());

        Iwork worker = new Employee(35, "Alex", false,
                "Manager", 800000);
        worker.work();
        System.out.println(worker.getSalary());
    }
}

