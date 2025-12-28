package org.example;
public class Employee extends Human implements Iwork, Istudy {
    private String position;
    private float salary;

    public static String companyName = "AITU";
    public Employee (int age, String name, boolean isFemale,
                     String position, float salary ) {
        super(age,name,isFemale);
        this.position = position;
        this.salary= salary;
    }
    @Override
    public void work(){
        System.out.println("Employee is working.");
    }
    @Override
    public double getSalary(){
        return salary;
    }
    @Override
    public void study(){
        System.out.println("Employee studies new skills");
    }
    @Override
    public String getUniversity() {
        return "AITU";
    }
    @Override
    public String getInfo() {
        return  "Name: "+ name +" ,Age: " + age  + ", Position: " + position + ", Salary: " + salary;
    }
}
