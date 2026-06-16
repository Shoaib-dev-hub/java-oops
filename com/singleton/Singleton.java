package com.singleton;

public class Singleton {
    // we want this class should have atmost 1 object-we have to restrict free access of constructor.
    String name;
    private Singleton(String name){ // private constructor can be accessed only inside this class in this file,external people won't be
                         // able to create objects using this constructor.But we should give them a single instance whenever
                         // they demand.
        this.name=name;
    }

    private static Singleton instance;

    public static Singleton getInstance(){
        // Check whether that single instance is created or not, if not create, else simply return that one.
        if(instance==null){
            instance=new Singleton("Singleton instance");
        }
        return instance;
    }
}
