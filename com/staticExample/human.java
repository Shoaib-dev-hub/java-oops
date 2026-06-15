package com.staticExample;

public class human {
    int age;
    String name;
    float salary;
    boolean isMarried;
    static long population;

    public human(int age,String name,float salary,boolean isMarried){
        this.age=age;
        this.name=name;
        this.salary=salary;
        this.isMarried=isMarried;
        human.population+=1;// Convenient.
        // this.population+=1;// This also works fine.

        // this.population:- does obj being created have a specific population?(no),does the class of shoaib has population as static
        // ?(yes), so increment it.
        // human.population:- directly increment static field whenever any new obj is being created.
    }
}
