package org.example;

public abstract class Human {
    protected int age;
    protected String name;
    protected boolean isFemale;

    public Human(int age, String name, boolean isFemale){
        this.age = age;
        this.name = name;
        this.isFemale = isFemale;
    }
    public void introduce(){
        System.out.println("Hello, my name is " + name);
    }

    public abstract String getInfo() ;

}

