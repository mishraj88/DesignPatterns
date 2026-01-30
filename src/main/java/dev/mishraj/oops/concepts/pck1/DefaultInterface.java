package dev.mishraj.oops.concepts.pck1;

interface DefaultInterface {

    //fields in interface are implicitly public and final => and must be initialized
    // you can't use private and protected modifiers
    String interfaceMessage = "Hello World!";
    void displayMessage(String message);

    // you can't use private, protected and native access modifiers to default method scope.
    // it is implicitly public
    default void displayDefaultMessage( String message) {
        //try to change the message stored
        //interfaceMessage = message; // compilation error: cannot assign value to a final variable
        System.out.println("Display default message:"+interfaceMessage + " and this is message passed as argument: "+message);
    }

    // static methods in interface could be private
    private static void displayPrivateStaticMessage(String message ){
        System.out.println("Display Private Static message: "+interfaceMessage+" and this is message passed as argument: "+message);
    }

    //can't use protected against a static method in interface
    // compilation issue
    /*protected static void displayProtectedStaticMessage(String message){
        System.out.println("Display Protected Static message: "+interfaceMessage+" and this is message passed as argument: "+message);
    }*/

    //can't use native in interfaces static method
    // compilation issue
    /*native static void displayNativeStaticMessage(){

    }*/

    public static void displayPublicStaticMessage(String message){
        displayPrivateStaticMessage("message from public static method to private static method");
        System.out.println("Display public static message: "+ interfaceMessage+" and this is message passed as argument: "+ message);

    }
}
