package com.staticExample;

public class Main {
    public static void main(String[] args) {
        human shoaib=new human(23,"Shoaib malik",1500000,true);
        human samee=new human(23,"Sheikh samee",1500000,false);
        System.out.println(shoaib.isMarried);
        System.out.println(samee.isMarried);

        // Static is something which is not specific to an object, rather common for all objects, like for humans total 
        // population.Thus whenever a new object of human is created, same population should reflect in all

        System.out.println(human.population);
        System.out.println(human.population);

        // Static fields can be accessed without objects.
        // shoaib.population:- does shoaib have a specific population?(no), does the class of shoaib has population as static
        // ?(yes), so print this one.
        // human.population:- directly access the static variable.

        // Note:- main method of a class is declared static because we want it to run without the need of first creating
        // object and then calling it using that object.If this is not kept static, we won't be able to run our programs in
        // java as we need to create those objects in some main method, main will run then only objects will be created at 
        // runtime.
    }
}
