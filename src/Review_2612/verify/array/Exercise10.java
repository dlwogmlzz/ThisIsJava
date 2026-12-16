package Review_2612.verify.array;

import java.util.Scanner;

public class Exercise10 {
    public static void main(String[] args) {
        boolean run = true;
        int studentNum = 0;
        int[] scores = null;
        Scanner sc = new Scanner(System.in);

        while(run) {
            System.out.println("--------------------------------------------------------");
            System.out.println("1. 学生数 | 2. 点数入力 | 3. 点数リスト | 4. 分析 | 5. 終了");
            System.out.println("--------------------------------------------------------");
            System.out.print("選択> ");

            int selectNo = sc.nextInt();

            if (selectNo == 1) {
                System.out.print("学生数> ");
                studentNum = sc.nextInt();
                scores = new int[studentNum];
            } else if (selectNo == 2) {
                for (int i=0; i<scores.length; i++) {
                    System.out.print("scores[" + i + "]>");
                    scores[i] = sc.nextInt();
                }
            } else if (selectNo == 3) {
                for (int i=0; i<scores.length; i++) {
                    System.out.println("scores[" + i + "]:" + scores[i]);
                }
            } else if (selectNo == 4) {
                int max = 0;
                int sum = 0;
                double avg = 0;
                for (int i=0; i<scores.length; i++) {
                    max = (max<scores[i])?scores[i]:max;
                    sum += scores[i];
                }
                avg = (double) sum / studentNum;
                System.out.println("最高点数: " + max);
                System.out.println("平均点数: " + avg);
            } else if (selectNo == 5) {
                run = false;
            }
        }

        System.out.println("プログラム終了");
    }
}
