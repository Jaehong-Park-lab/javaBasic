package extends1.access.parent;

public class Parent {

    public int publicValue;
    protected int protectedValue;
    int defalutValue;
    private int privateValue;

    public void publicMethod() {
        System.out.println("Parent.publicMethod");
    }

    protected void protectedMethod() {
        System.out.println("Parent.protectedMethod");
    }

    void defaltMethod() {
        System.out.println("Parent.defaltMethod");
    }

    private void privateMethod() {
        System.out.println("Parent.privateMethod");
    }

    public void printParent() {
        System.out.println("==Parent 메서드 안==");
        System.out.println("publicValue = " + publicValue);
        System.out.println("proatectedValue = " + protectedValue );
        System.out.println("defalutValue = " + defalutValue);
        System.out.println("privateValue = " + privateValue);

        //부모 메서드 안에서 모두 접근 가능
        defaltMethod();
        privateMethod();
    }
}
