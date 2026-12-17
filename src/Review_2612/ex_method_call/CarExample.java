package Review_2612.ex_method_call;

// Car객체 외부에서 메서드 호출
public class CarExample {

    public static void main(String[] args) {
        Car myCar = new Car();

        myCar.keyTurnOn();
        myCar.run();

        int speed = myCar.getSpeed();   // 현재 속도
        System.out.println("현재 속도: " + speed + "km/h");
    }
}
