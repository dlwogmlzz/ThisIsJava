package Review_2612.ex_singleton;

public class SingletonExample {

    public static void main(String[] args) {
        // Singleton obj1 = new Singleton();   // new 연산자로 접근 못함. (외부에서 생성자 접근을 못하도록 private로 막았기 때문에)
        // singleton객체를 얻을수 있는 방법 - static 메소드(getInstance())로 호출한다.
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();

        if (obj1 == obj2) { // 하나의 객체만 호출하기 때문에 똑같음.
            System.out.println("같은 Singleton 객체 입니다.");
        } else {
            System.out.println("다른 Singleton 객체 입니다.");
        }
    }
}
