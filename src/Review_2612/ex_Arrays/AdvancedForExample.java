package Review_2612.ex_Arrays;

public class AdvancedForExample {

    public static void main(String[] args) {
        int[] scores = { 95, 62, 71, 88, 100 };

        int sum = 0;
        for (int score : scores) { // 타입변수, 배열
            sum += score;
        }

        System.out.println("점수 총합 = " + sum);

        double avg = (double)sum / scores.length;
        System.out.println("평균 = " + avg);
    }
}
