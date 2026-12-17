* 정적(static) 멤버
  ▶ 정적 멤버란 클래스에 고정된 필드와 메소드를 말한다.
    ● 이들을 각각 정적 필드, 정적 메소드라고 부른다.
  ▶ 정적 멤버는 클래스에 소속된 멤버로 객체 내부에 존재하지 않고, 메소드 영역에 존재한다.
    ● 정적 멤버는 객체를 생성하지 않고 **클래스로 바로 접근해서 사용**한다.


* 정적 멤버 선언
  ▶ 필드 또는 메소드를 선언할 때 **static** 키워드를 붙이면 된다.
* 정적 멤버 사용
  ▶ 클래스 이름과 함께 도트(.)연산자로 접근할 수 있다.

* 인스턴스 멤버 선언 vs 정적 멤버 선언의 기준
  ▶ 필드
    ● 객체 마다 가지고 있어야할 데이터 ⇒ 인스턴스 필드
    ● 공통적인 데이터 ⇒ 정적 필드

    ```java
    // 필드인 경우
    public class Calculator {
        // 인스턴스 필드
        String color;                // 계산기 별로 색깔이 다를 수 있다.

        // 정적 필드
        static double pi = 3.14159;  // 계산기에서 사용하는 파이(π)값은 동일하다.
        
    }
    ```

  ▶ 메소드
    ● 인스턴스 필드로 작업해야 할 메소드 ⇒ 인스턴스 메소드
    ● 인스턴스 필드로 작업하지 않는 메소드 ⇒ 정적 메소드

    ```java
    // 메소드인 경우
    public Calculator {
        String color;
        void setColor(String color) { this.color = color; }
        static int plus(int x, int y) { return x + y; }
        static int minus(int x, int y) { return x - y; }
    }
    ```


* 정적 초기화 블록
  ▶ 클래스가 메소드 영역으로 **로딩될 때 자동으로 실행**하는 블록이다.
    ```java
   static {
        /*
            정적 필드 초기화 가능(instance필드✖)
            정적 메소드 호출 가능(instance메소드 호출✖)  
        */
    }
    ```
  ▶ 정적 필드의 복잡한 초기화 작업과 정적 메소드를 호출할 수 있다.
  ▶ 클래스 내부에 여러 개가 선언되어도 상관없다. 선언된 순서대로 실행된다.

    ```java
    public class Television {
        static String company = "Samsung";
        static String model = "LCD";
        static String info;
  
        static {
            info = company + "_" + model;
        }     
    }
    ```

* 정적 메소드와 정적 블록 작성시 주의할 점
  ▶ 객체가 없어도 실행할 수 있기 때문에
  ▶ 이들 블록 내부에 인스턴스 필드나 인스턴스 메소드를 사용할 수 없다.
  ▶ 객체 자신의 참조인 **this를 사용할 수 없다**.(static은 객체 없이 사용가능한데, this가 있다는 건 객체가 있다는 뜻)