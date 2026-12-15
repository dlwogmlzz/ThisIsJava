package Review_2612.ex_while;

import java.util.Scanner;

public class DoWhileExample {

    public static void main(String[] args) {
        System.out.println("메시지를 입력하세요.");
        System.out.println("프로그램을 종료하려면 q를 입력하세요.");

        Scanner sc = new Scanner(System.in);
        String inputString;

        int i = 0;

        do {
            System.out.print(">");
            inputString = sc.nextLine();    // 사용자가 입력하면 그 문자를 inputString에 저장.
            System.out.println(inputString);
        } while( !inputString.equals("q") );
        // q를 입력하면 종료하고 아래의 출력문을 출력한다.
        System.out.println();
        System.out.println("프로그램 종료!!");

//        Scanner sc = new Scanner(System.in);
//        String inputString = sc.nextLine();
//        System.out.println(inputString);
    }
}
