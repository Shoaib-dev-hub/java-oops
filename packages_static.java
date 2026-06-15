import static com.a.greet;

public class packages_static {
    public static void main(String[] args) {
        Student stu=new Student();
        System.out.println(stu); // Student@372f7a8d 
        // Reason:- println calls the String.valueOf(stu) which returns null(if stu is null) or stu.toString().
        // if class doesn't have toString() method, it continues with default toString() method:-
        // getClass().getName() + "@" + Integer.toHexString(hashCode());
        // This toString() can be overridden with the help of (@override) to print fome other thing.

        // packages:-
        // These are like folders where we can store classes.A package cannot have duplicate classes.Packages let us organize
        // our classes in a hierarchial manner.

        greet();
    }

    public static void message(){
        System.err.println("Hi there");
    }
}

class Student{
    int roll;
    String name;
    float marks;
}
