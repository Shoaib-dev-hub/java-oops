package com.staticExample;

public class innerClasses2 {
    static class Test{ 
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
        Test innerObj=new Test(100,"Math","Tough");
        // Here main can direcly make objects of static Test as they now it doesn't need objects of innerClasses2 to access
        // the Test(being static).
    }
}
