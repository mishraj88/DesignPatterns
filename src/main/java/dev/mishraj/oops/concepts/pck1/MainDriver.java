package dev.mishraj.oops.concepts.pck1;
class DefaultClassDemo {
    private String value;

    DefaultClassDemo(String value ){
        this.value = value;
    }

    private String displayPrivateContent(){
        return this.value;
    }

    public String displayPublicContent(){
        return displayPrivateContent();
    }

    protected void displayProtectedContent() {
        String val = displayPrivateContent();
        System.out.println("Protected Content: "+val);
    }

    void displayDefaultContent(){
        String val = displayPublicContent();
        System.out.println("Default Message Content: "+ val);
    }
}
public class MainDriver {

    public static void main(String[] args) {
        var obj = new DefaultClassDemo("abc");
        System.out.println("Public method called: "+obj.displayPublicContent());

        System.out.println("calling protected method: ");
        obj.displayProtectedContent();

        System.out.println("calling default or package private method: ");
        obj.displayDefaultContent();


        System.out.println("calling private method: compilation issue");

        // obj.displayPrivateContent(); // compilation issue -> has private access
    }
}
