package Review_2612.ex_while;

import java.io.IOException;

public class WhileKeyControlExample {

    public static void main(String[] args) throws IOException {
        boolean run = true;
        int speed = 0;
        int KeyCode = 0;

        while(run) { // 무한루프발생
            if (KeyCode!=13 && KeyCode!=10) { // Enter키의 키코드(13, 10)가 아니라면
                System.out.println("-----------------------------");
                System.out.println("1.증속|2.감속|3.중지");
                System.out.println("-----------------------------");
                System.out.print("선택:");
            }
            KeyCode = System.in.read();       // 키보드의 키코드값을 읽는다.

            if(KeyCode == 49) {
                speed++;
                System.out.println("현재 속도는: " + speed + "입니다.");
            } else if(KeyCode == 50) {
                speed--;
                System.out.println("현재 속도는: " + speed + "입니다.");
            }else if(KeyCode == 51) {
                run = false;
            }
        }
        System.out.println("프로그램이 종료되었습니다.");
    }
}
