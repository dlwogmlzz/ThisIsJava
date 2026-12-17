package Review_2612.ex_return;

public class Car {
    int gas;

    void setGas(int gas) {
        this.gas = gas; // 매개변수의 이름과 필드의 이름이 동일할 경우 메서드내, 블록내에서 gas가 사용되면 우선순위는 매개변수에 있기 때문에 필드의 gas를 지정해주기 위해서 this를 붙여줘야한다.
    }

    boolean isLeftGas() {
        if (gas == 0) {
            System.out.println("gas가 없습니다.");
            return false;
        }
        System.out.println("gas가 있습니다.");
        return true; // 여기에 return이 없으면 에러
    }

    void run() {
        while(true) {
            if (gas > 0) { // 연료가 있을경우
                System.out.println("차가 달립니다.(gas잔량: " + gas + ")");
                gas--; // gas -= 1;
            } else {
                System.out.println("차를 멈춥니다..(gas잔량: " + gas + ")");
                return; // void는 return이 없는데, 종료를 위해서 return으로 하는 방식이있다.
            }
        }
    }
}
