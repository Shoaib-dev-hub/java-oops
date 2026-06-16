package com.staticExample;

public class innerClasses1 { // This is an outer class, it can't be static,because static belongs to some class.
    // This can be declared static as it belongs to innerClasses.Currently non-static, so it depends on objects
    // of innerClasses.
    class Test{ 
       int marks;
       String subject;
       String difficulty;

        Test(int marks,String subject,String difficulty){
         this.marks=marks;
         this.subject=subject;
         this.difficulty=difficulty;
        }
    }

    public static void main(String[] args) {
        // Test major=new Test(100,"Math","Tough"); // for Test, we need object of innerClasses;
        innerClasses1 outerObj=new innerClasses1();
        Test innerObj=outerObj.new Test(100,"Math","Tough");

        // Like in previous examples, static methods cannot run non static methods direcly, but could with the help of 
        // object, same is been done here.
    }
}
