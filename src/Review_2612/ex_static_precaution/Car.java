package Review_2612.ex_static_precaution;

public class Car {
    int speed;  // 인스턴스 필드

    void run() {
        System.out.println(speed + "으로 달립니다.");
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.speed = 60;
        myCar.run();
    }
}
