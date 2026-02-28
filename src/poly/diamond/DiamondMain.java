package poly.diamond;

public class DiamondMain {

    public static void main(String[] args) {
        InterfaceA a = new Child();
        a.mehtodA();
        a.methodCommon();

        InterfaceB b = new Child();
        b.mehtodB();
        b.methodCommon();
    }
}
