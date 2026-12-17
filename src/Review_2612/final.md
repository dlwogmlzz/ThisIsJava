* final 필드
  ▶ final : 최종적인
  ▶ final 필드 = 최종적인 값을 갖고 있는 필드 = 값을 변경할 수 없는 필드

  ▶ final 필드의 딱 한번의 초기값 지정 방법
    ● 필드 선언시 한번
    ● 아니면 생성자에서 한번

    ```java
    public class Person {
        final String nation = "Korea";      // final이 붙어서 다시는 수정 할 수 없는 필드. 
        final String ssn;                   // 초기값이 없지만 값이 한번은 들어올것임. 값이 들어오면 수정 안됨.
        String name;

        public Person(String ssn, String name) {
            this.ssn = ssn;                 // 위의 초기값 없이 선언된 final필드 ssn은 생성자에서만 값을 한번 줄 수 있다. 
            this.name = name;
        }
    }
    ```

* 상수(static final)
  ▶ 상수 = 정적 final 필드
    ● final 필드:
      ✓객체마다 가지는 불변의 인스턴스 필드
    ● 상수(static final):
      ✓객체마다 가지고 있지 않고, 메소드 영역에 클래스별로 관리되는 불변의 정적 필드
      ✓공용 데이터로서 사용

* 상수 선언과 초기화
  ▶ 상수 이름
    ● 전부 대문자로 작성하는 것이 관례
    ● 다른 단어가 결합되면 _로 연결하는 것이 관례
  
  ▶ 초기화 방법
    ```java
         
      /*
        static final 타입 상수 [ = 초기값 ];
        static final 타입 상수;
        static {
           상수 = 초기값;(※계산식이 될수 있음.)
        }
      */
      static final double EARTH_RADIUS = 6400;      // 선언과 동시에
      static final double EARTH_SURFACE_AREA;       // 계산이 필요한 값이라면, static블록에서 작성함.
      
      static {
        EARTH_SURFACE_AREA = 4 * Math.PI * EARTH_RADIUS * EARTH_RADIUS; // Math.PI는 자바에서 제공하는 상수.(표준 API)
      }
    }
    ```
