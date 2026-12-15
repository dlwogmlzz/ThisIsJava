package Review_2612.ex_Arrays;

public class ArrayCreateByValueListExample2 {
    public static void main(String[] args) {
        int[] scores;
        scores = new int[] { 100, 85, 91 };

        int sum1 = 0;
        for (int i=0; i<3; i++) {
            sum1 += scores[i];
        }
        System.out.println("총합: " + sum1);

        int sum2 = add( new int[] { 100, 85, 91} ); // 배열 매개변수를 호출할때도 【new int[]】를 기재해야 됨!!!
        System.out.println("총합: " + sum2);
    }

    public static int add(int[] scores) {
        int sum = 0;
        for (int i=0; i<3; i++) {
            sum += scores[i];
        }
        return sum;
    }
}
