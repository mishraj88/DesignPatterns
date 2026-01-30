package dev.mishraj.oops.concepts;


class Parent {
    private Parent (){
        this("Constructor");
        System.out.println("Parent Class Default Constructor");
    }
    Parent (String s){
        System.out.println("Parent Class Param "+s);
    }
}
public class InheritenceTest extends Parent {
    InheritenceTest(){
        this("Constructor");
        System.out.println("Child Class Default Constructor");
    }
    InheritenceTest(String s){
        super("super");
        System.out.println("Child Class Param Constructor "+s);
    }
    public static void main(String[] args) {
        InheritenceTest obj = new InheritenceTest();
    }
}
