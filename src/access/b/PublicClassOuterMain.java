package access.b;

import access.a.PublicClass;

public class PublicClassOuterMain {
    public static void main(String[] args) {
        PublicClass publicClass = new PublicClass();

        //다른 패키지 접근 불가
//        DefaltClass1 class1 = new DefaltClass1();
//        DefaltClass2 class2 = new DefaltClass2();
    }
}
