package com.staticExample;

// Initialization of static variables
public class staticInt {
    static int a=4;
    static int b;

    static{
        System.out.println("I am a static block, i run once when class is loaded for making objects");
        System.out.println("I can be used for initialization of static stuff");
        b=a*5;
    }

    public static void main(String[] args) {
        System.out.println(a+" "+b);

        staticInt obj=new staticInt();
        System.out.println(staticInt.a);
        System.out.println(obj.a);

        staticInt.b+=3;

        staticInt obj2=new staticInt();
        System.out.print(obj2.b+" ");
        System.out.print(obj.b);

        // Execution:- At first static content is initialized(a=4, b=0), then static block and then the main(again static).
        
    }
}
