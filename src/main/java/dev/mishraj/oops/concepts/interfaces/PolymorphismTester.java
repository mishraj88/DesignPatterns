package dev.mishraj.oops.concepts.interfaces;

/**
 * Output
 * =======
 * /Library/Java/JavaVirtualMachines/openjdk.jdk/Contents/Home/bin/java -javaagent:/Applications/IntelliJ IDEA CE.app/Contents/lib/idea_rt.jar=54967:/Applications/IntelliJ IDEA CE.app/Contents/bin -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath /Users/pratima/Projects/DesignPatterns/target/classes:/Users/pratima/.m2/repository/org/assertj/assertj-core/3.27.6/assertj-core-3.27.6.jar:/Users/pratima/.m2/repository/net/bytebuddy/byte-buddy/1.17.7/byte-buddy-1.17.7.jar:/Users/pratima/.m2/repository/org/projectlombok/lombok/1.18.34/lombok-1.18.34.jar dev.mishraj.oops.concepts.interfaces.PolymorphismTester
 * 70 Penguins are Eating
 * 90 Birds are There
 *
 * Process finished with exit code 0
 *
 * Reason:
 * Java gives Runtime Polymorphism only for instance methods
 * but for fields such as count -> they are injected at compile time -> no runtime resolutions for fields are done
 *
 * So when you run the program -> runtime polymorphism kicks in and eat() method from Penguin is triggerred and reads the count from the object
 *
 * but when you say bird.count -> and bird being the parent class reference resolves the count variable defined in parent class
 * and does not resolve it to actual objects count variable
 *
 * so bird.count = 90;
 */
class Bird {
    int count = 90;
    void fly() {
        System.out.println(count +" Bird are flying");
    }
    void eat() {
        System.out.println(count +" Bird are Eating");
    }

}

class Penguin extends Bird {
    int count = 70;
    void swim() {
        System.out.println(count +" Penguins are swimming");
    }
    void eat() {
        System.out.println(count +" Penguins are Eating");
    }
}

public class PolymorphismTester {
    public static void main(String[] args) {
        Bird bird = new Penguin();
        //bird.swim();
        bird.eat();
        System.out.println(bird.count +" Birds are There");
    }
}
