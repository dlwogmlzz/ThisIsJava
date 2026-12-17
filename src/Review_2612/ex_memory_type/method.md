* 메소드(method)

  ▶ 메소드 이름
    ● 숫자로 시작하면 안되고, $와 _를 제외한 특수 문자를 사용하지 말아야 한다.
    ● 관례적으로 메소드명은 소문자로 작성한다.
    ● 서로 다른 단어가 혼합된 이름이라면 뒤이어 오는 단어의 첫 머리 글자는 대문자로 작성한다. ex) startEngine

  * 리턴(return)문

    ▶ 메소드의 실행을 중지하고 리턴값을 지정하는 역할을 한다.
      ● 반드시 리턴(return)문을 사용해서 리턴값을 지정해야 한다.
      ● return문 뒤에는 실행문이 올 수 없다.
        예외
    ```java
        boolean isLeftGas() {
            if(gas == 0) { // 조건문이 있기 때문에 유효!!
                System.out.println("gas가 없습니다.");
                return false;
            }
            System.out.println("gas가 있습니다.");
            return true;
    
        }
    ```
  