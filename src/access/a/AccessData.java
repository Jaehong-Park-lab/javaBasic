package access.a;

public class AccessData {

    public int publicField;
    int defaltField;
    private int privateField;

    public void publicMethod() {
        System.out.println("publicMethod 호출 " + publicField);
    }

    void defaltMehtod() {
        System.out.println("defaltMethod 호출 " + defaltField);
    }

    private void privateMethod() {
        System.out.println("privateMethod 호출 " + privateField);
    }

    public void innerAccess() {
        System.out.println("내부 호출");
        publicField = 100;
        defaltField = 100;
        privateField = 100;
        publicMethod();
        defaltMehtod();
        privateMethod();
    }
}
