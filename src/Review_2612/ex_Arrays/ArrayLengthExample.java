package Review_2612.ex_Arrays;

public class ArrayLengthExample {

    public static void main(String[] args) {
        int[] scores = { 88, 100, 42 };

        int sum = 0;
        for (int i=0; i<scores.length; i++) {
            System.out.println(scores[i]);
            sum += scores[i];
        }
        System.out.println("총합: " + sum);

        double avg = (double) sum / scores.length;
        System.out.println("평균: " + avg);

    }
}
