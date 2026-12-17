package Review_2612.ex_singleton;

public class Singleton {
    // 자기 자신의 타입 생성
    private static Singleton singleton = new Singleton();

    // 싱글톤 생성자 작성
    private Singleton() {
    }

    // 정적 메소드 작성
    static Singleton getInstance() {
        return singleton;   // 리턴되는건 singleton 객체 하나뿐!!
    }
}
