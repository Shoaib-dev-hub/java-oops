package com.staticExample;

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

public class innerClasses3 {
    public static void main(String[] args) {
        Test innerObj=new Test(100,"Math","Tough");
        // Test is now a outer class, so we don't need to make it static or make objects of innerClasses3 first to access
        // it.
    }
}
