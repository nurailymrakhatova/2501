package org.example;
public final class Student extends Human implements Istudy {

    public final String university;
    public double gpa;

    public Student(int age, String name, boolean isFemale,
                   String university, double gpa) {
        super(age, name, isFemale);
        this.university = university;
        this.gpa = gpa;
    }
    @Override
    public void study() {
        System.out.println(name + " is studying");
    }
    @Override
    public String getUniversity() {
        return university;
    }
    public final void showGpa() {
        System.out.println("GPA: " + gpa);
    }
    @Override
    public String getInfo() {
        return "Name: "+ name +" ,Age: " + age + ", University: " + university + ", GPA: " + gpa;
    }
}
