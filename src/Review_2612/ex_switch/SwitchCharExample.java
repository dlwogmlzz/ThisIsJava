package Review_2612.ex_switch;

public class SwitchCharExample {
    public static void main(String[] args) {
        char grade = 'B'; // char 타입도 정수 타입

        switch(grade) { // 여기 괄호 부분에는 정수 타입이면 다 가능함.
            case 'A':
            case 'a':
                System.out.println("우수 회원입니다.");
                break;
            case 'B':
            case 'b':
                System.out.println("일반 회원입니다.");
                break;
            default:
                System.out.println("그냥 손님입니다.");
        }
    }
}
