package dev.mishraj;

import dev.mishraj.design.pattern.singleton.ThreadSafeSingleton;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        // below line not possible because constructor is private
        //ThreadSafeSingleton object1 = new ThreadSafeSingleton();
        ThreadSafeSingleton object1 = ThreadSafeSingleton.getInstance();

        ThreadSafeSingleton object2 = ThreadSafeSingleton.getInstance();


        testSingletonProperties(object1, object2);
        //assertTrue(object2 == object1);

    }

    private static void testSingletonProperties(ThreadSafeSingleton object1, ThreadSafeSingleton object2) {
        if(object1 == object2){
            System.out.println("singleton implemented");
        }else{
            System.out.println("singleton failed");
        }
    }
}