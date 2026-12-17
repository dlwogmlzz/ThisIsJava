package Review_2612.other_constructor_call.constructor_overloading;

public class Car {
    String company = "현대자동차";
    String model;
    String color;
    int maxSpeed;

    Car() {}

    // 생성자 오버로딩
    Car(String model) {
//        this.model = model;
//        this.color = null;
//        this.maxSpeed = 0;

        // this는 생성자의 제일 첫번째 줄에 있어야 된다!!!
        // System.out.println(); // 안됨!!!
        this(model, null, 0);
        // System.out.println(); // 이건됨
    }

    Car(String model, String color) {
//        this.model = model;
//        this.color = color;
//        this.maxSpeed = 0;
        this(model, color, 0);

    }
    // 생성자 초기화 코드,
    Car(String model, String color, int maxSpeed) {
        this.model = model;
        this.color = color;
        this.maxSpeed = maxSpeed;
    }
}
