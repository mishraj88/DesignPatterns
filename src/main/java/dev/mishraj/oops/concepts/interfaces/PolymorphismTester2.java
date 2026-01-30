package dev.mishraj.oops.concepts.interfaces;

class A {
    private String privateValue;

    final int finalCount =90;

    void defaultShow(){
        System.out.println("A defaultShow()");
    }

    final void finalShow(){
        System.out.println("A finalShow() ");
        System.out.println("DefaultInteger: "+defaultInteger);
    }

    Integer defaultInteger = null;





}
public class PolymorphismTester2 {
}
