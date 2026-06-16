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

        // greeting(); // we cannot call a non-static method inside a static method.
        // greeting() being non-static depends on instances and main being static doesn't depend on instances.
        fun(); // Main.fun() is more convenient.

        Main obj=new Main();
        obj.greeting();

        obj.fun2();
    }

    static void fun(){
        // greeting(); // Same story.
        System.out.println("I am a static method/member of Main class");
    }

    void fun2(){
        // This will be called by a static method(be it main->fun2 or main->fun->fun2) with the help of object of Main, so 
        // if we will be having object at this point, this greeting below is called for that which is fine.
        greeting();
    }

    void greeting(){
        fun(); // static can be called from anywhere.
        Main.fun(); // More convinient
        System.out.println("I am a non static method of the class main");
    }
}
