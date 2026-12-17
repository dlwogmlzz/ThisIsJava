* 싱글톤(Singleton)
  ▶ 하나의 애플리케이션 내에서 단 하나만 생성되는 객체를 말한다.

* 싱글톤을 만드는 방법
  ▶ 외부에서 new 연산자로 생성자를 호출할 수 없도록 막는다.
    ● private 접근 제한자를 생성자 앞에 붙인다.

  ▶ 클래스 자신의 타입으로 정적 필드를 선언하고, 자신의 객체를 생성해 초기화한다.
    ● private 접근 제한자를 붙여 외부에서 필드값을 변경할 수 없도록 막는다.
  
  ▶ 외부에서 호출할 수 있는 정적 메소드인 getInstance()를 선언한다.
    ● 정적 필드에서 참조하고 있는 자신의 객체를 리턴하도록 한다.

    ```java
        public class 클래스 {
            // 정적 필드
            private static 클래스 singleton = new 클래스();
  
            // 생성자
            private 클래스() {}     
        
            // 정적 메소드
            static 클래스 getInstance() {      // getInstance()자기 자신의 객체를 리턴함. 항상 하나의 객체만!!(singleton)
                return singleton;
            }
        }   
    
    ```

* 싱글톤 얻는 방법
클래스 변수1 = 클래스.getInstance();
클래스 변수2 = 클래스.getInstance();

이렇게 선언해도 똑같은 객체가 리턴된다.(singleton)