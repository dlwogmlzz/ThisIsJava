package Review_2612.verify.ifforetc;

import java.util.Scanner;

public class Exercise07 {

    public static void main(String[] args) {
        boolean run = true;
        int balance = 0; // 잔고
        Scanner sc = new Scanner(System.in);

        while(run) {
            System.out.println("---------------------------------");
            System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
            System.out.println("---------------------------------");
            System.out.print("선택> ");

            int menuNum = sc.nextInt(); // 키보드로 입력된 수를 얻고 싶을때 nextInt

            switch (menuNum) {
                case 1:
                    System.out.print("예금액>");
                    balance += sc.nextInt();      // 사용자가 입력한 예금액을 읽고 balance에 담는다.
                    break;
                case 2:
                    System.out.print("출금액>");
                    balance -= sc.nextInt();      // 잔고를 빼고 나머지 값을 balance에 담는다.
                    break;
                case 3:
                    System.out.print("잔고>");
                    System.out.println("잔고는 " + balance + "원 입니다.");
                    break;
                case 4:
                    run = false;
                    break;
            }
            System.out.println();
        }
        System.out.println("프로그램 종료");
    }
}
