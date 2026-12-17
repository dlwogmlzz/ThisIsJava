package Review_2612.constructor_overloading;

public class Car {
    String company = "현대자동차";
    String model;
    String color;
    int maxSpeed;

    Car() {}

    // 생성자 오버로딩
    Car(String model) {
        this.model = model;
    }

    Car(String model, String color) {
        this.model = model;
        this.color = color;
    }

    Car(String model, String color, int maxSpeed) {
        this.model = model;
        this.color = color;
        this.maxSpeed = maxSpeed;
    }

    Car(String model, int maxSpeed, String color) { // 타입의 순서가 다름.
        this.model = model;
        this.color = color;
        this.maxSpeed = maxSpeed;
    }
}
