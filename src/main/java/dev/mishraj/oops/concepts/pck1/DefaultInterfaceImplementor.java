package dev.mishraj.oops.concepts.pck1;

public class DefaultInterfaceImplementor implements DefaultInterface{

    @Override
    public void displayMessage(String message) {
        System.out.println("message from implemented class, overriding the abstract method");
    }

    /*@Override
    public void displayDefaultMessage(String message){
        System.out.println("overridden default message");
    }*/


    public static void main(String[] args) {
        DefaultInterface obj = new DefaultInterfaceImplementor();

        obj.displayDefaultMessage("hello");
        obj.displayMessage("hello abstract");

        //DefaultInterfaceImplementor.super.displayPublicStaticMessage("hi!");

        DefaultInterface.displayPublicStaticMessage("Hi");

    }
}
