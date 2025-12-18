package org.example;

public class Human {
    private int age;
    private String name;
    private boolean isFemale;

    public Human(int age, String name, boolean isFemale){
        this.age = age;
        this.name = name;
        this.isFemale = isFemale;
    }
    public void introduce(){
        System.out.println("Hello, my name is " + name);
    }

    public String getInfo() {
        return "name: " + name + ", Age: " + age;
    }
    public int getAge(){ return age; }
    public void setAge(int age) { this.age= age; }

    public String getName(){ return name; }
    public void setName(String name) { this.name = name; }

    public boolean isFemale(){ return isFemale; }
    public void setFemale(boolean female) { isFemale= female; }
}

