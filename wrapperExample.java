public class wrapperExample {
    public static void main(String[] args) {
        int a=10;// not object
        int b=20;// not object

        Integer num1=45;// object
        Integer num2=46;// object

        swap(a,b);// pass by value,no swap
        System.out.println(a +" "+ b);
        swap(num1,num2);
        System.out.println(num1+" "+num2);

        // final int bonus=2;
        // bonus=3; // no update allowed on final variable, must be initialized while declaring

        final Student shoaib=new Student();
        shoaib.name="Malik"; // shoaib will always point to this object(we can't to someone else), but contents of object can be 
        // modified obviously.

        // Garbage Collector:- In java, there is nothing like a destructor, garbage collector itself removes dangling objects.
        // But java allows us to notify it what we wanna do when garbage collector removes an object via a finalize() method.

        Student andy;
        for (int index = 1; index <= 1000000000; index++) {
            andy=new Student();
        }
    }

    // static void swap(int a,int b){// pass by value, no swap
    //     int c=a;
    //     a=b;
    //     b=c;
    // }

    static void swap(Integer a,Integer b){ // pass by reference
        Integer c=a;
        a=b;
        b=c;
        // Still no swap, because Integer is "final" class(content cannot be modified).
    }
}

class Student{
    final int roll=68; // can't be modified for any object of this class.
    String name;
    float marks;

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Object met death lol");
    }
}
