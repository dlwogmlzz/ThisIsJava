package Review_2612.ex_classnew;

public class CarExample {

    public static void main(String[] args) {
        Car myCar = new Car();

        System.out.println("제작회사: " + myCar.company);
        System.out.println("모델명: " + myCar.model);
        System.out.println("색상: " + myCar.color);
        System.out.println("최고속도: " + myCar.maxSpeed);
        System.out.println("현재속도: " + myCar.speed);

        myCar.speed = 80;
        System.out.println("현재속도: " + myCar.speed);

    }
}
