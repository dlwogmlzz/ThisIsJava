* 생성자 오버로딩
 ▶ 매개변수의 타입, 개수, 순서다 다른 생성자를 여러개 선언하는 것.

 ```java
    Car(String model, String color) { ... }
    Car(String color, String model) { ... } // 오버로딩이 아님
```

* 다른 생성자 호출( this() )
  ▶ 생성자가 오버로딩되면 생성자 간의 중복된 코드가 발생할 수 있다.
  ▶ 초기화 내용이 비슷한 생성자들에서 이러한 현상을 많이 볼 수 있다.

```java
Car(String model) { // 중복코드1
    this.model = model;
    this.color = "은색";
    this.maxSpeed = 250;
}

Car(String model, String color) { // 중복코드2
    this.model = model;
    this.color = color;
    this.maxSpeed = 250;
}

Car(String model, String color, int maxSpeed) { // 중복코드3
    this.model = model;
    this.color = color;
    this.maxSpeed = maxSpeed;
}

// ▶ 위 중복코드 해결방법
  // ● 초기화 내용을 한 생성자에 몰아서 작성한다.
  // ● 다른 생성자는 초기화 내용을 작성한 생성자를 this(...)로 호출한다.

// 중복코드1 해결
Car(String model) {
    this(model, null, 0);
}

// 중복코드2 해결
Car(String model, String color) {
    this(model, color, 0);
}

// 중복코드3 해결
Car(String model, String color, int maxSpeed) {
    this.model = model;
    this.color = color;
    this.maxSpeed = maxSpeed;
}
```