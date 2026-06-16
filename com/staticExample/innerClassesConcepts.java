package com.staticExample;

public class innerClassesConcepts {
    static class Test{
        // String name;
        static String name;
        Test(String name){
        //    this.name=name;
           Test.name=name;
        }
    }

    public static void main(String[] args) {
        Test obj=new Test("Shoaib");
        Test obj1=new Test("Malik");

        // System.out.println(obj.name);
        // System.out.println(obj1.name);

        System.out.println(Test.name);

        // Note:- Since static stuff has nothing to do with objects, they are resolved(during compile time).
        
    }
}
