package dev.mishraj.oops.concepts.pck1;

public class AccessDefaultClassInSamePackage {

    public static void main(String[] args) {
        DefaultClassDemo obj = new DefaultClassDemo("xyz");

        System.out.println("Public method called: "+obj.displayPublicContent());

        System.out.println("calling protected method: ");
        obj.displayProtectedContent();

        System.out.println("calling default or package private method: ");
        obj.displayDefaultContent();


        System.out.println("calling private method: compilation issue");
    }
}
