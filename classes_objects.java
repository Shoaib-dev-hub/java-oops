import java.util.Arrays;

public class classes_objects {
    public static void main(String[] args) {
    //  System.out.println("Hello java");

     // To store roll no. of 5 students
     int [] rolls=new int[5];
     System.out.println(Arrays.toString(rolls));
     // To store name of 5 students
     String [] names=new String[5];
     System.out.println(Arrays.toString(names));

     // what about storing rolls,names and marks of a student togegher in a data structure?
     // Here we begin with object oriented programming.
     // Class=Can be used to define such complex data structures, it is a template/boiler point of properties of methods.
     // Every instance(object) of the class will have these properties(with possibly different values) and can use these methods.
     // Real examples:- Car(engine,price,seats) ==> Maruti(petrol,1 lakh,4), ferrari(diesel,1 crore,2).
     // Classes don't have any memory, but the objects do have as they are real.
     // Objects get memory from the heap, while as their references get memory from the stack.
     // The properties of class are called instance variables(outside the methods but inside the class).

     // Creating the objects
     Student shoaib; // referential variable of object(to be).It must be initialized
     shoaib=new Student();
     System.out.println(shoaib.roll);
     System.out.println(shoaib.name);
     System.out.println(shoaib.marks);

     Student[] students=new Student[5];
     System.out.println(Arrays.toString(students));

     // new Student[5] creates an array that can hold 5 Student references, but no Student objects are created yet.
     // If you want actual Student objects in the array, you must create them individually: using a loop
     
     // The new keyword dynamically allocates(at runtime,heap) memory and returns a reference to it for object.
     // Student() is the default constructor

     // In java, we cannot access the actual memory address of any object or variable.
     // int, float are primitive data types and they have default values as well.
     // String is not primitive. When any class's object is not initialized it's by default null(for non-primitives),
     // meanewhile java doesn't allow to interact with variables which are not initialized.

     // interacting with instance variables.
     shoaib.roll=68;
     shoaib.name="Shoaib Malik";
     shoaib.marks=91;

     // Instead, we write a custom constructor(method overloading) and pass the parameters to it.
     Student sami=new Student(58,"samee",92);
     System.out.println(sami.name);

     sami.greet();

     Student one=new Student(); // one and two (referential variables) point to same object in the heap.
     Student two=one;

     // Why new is not used for primitives:-In Java,primitive data types are not implemented as objects, which means they are 
     // stored in stack memory.In python,there are no primitive data types, which means everything is heap there, that's why it is slow.
     // i.e., a=10, 10 is an object in python. 
    } 
}

// For a student
class Student{
  int roll; // default 0
  String name; // default null
  float marks; // default 0.0

  void greet(){
    System.out.println("Hello my name is "+name);
    System.out.println("Hello my name is "+this.name);
  }

  Student(Student other){
    this.roll=other.roll;
    roll=other.roll;
    this.name=other.name;
    this.marks=other.marks;
  }

  Student(){// now we need to write this as we have overloaded the constructor
    // "this" can be used to call another constructor as well
    // Internally: new Student(13,"default person",100.0f)
    this(13,"default person",100.0f);
  }

  Student(int roll,String name,float marks){
    this.roll=roll;
    //roll=roll; not allowed, roll stores default value 0.
    //roll=rollnum; allowed
    //using this is convenient, this is referring to the object which is being created by this constructor.
    this.name=name;
    this.marks=marks;
  }
}