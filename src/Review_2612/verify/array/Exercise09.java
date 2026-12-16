package Review_2612.verify.array;

// 주어진 배열의 전체 항목 합과 평균값을 구해보세요.(중첩 for문을 이용.)

public class Exercise09 {

    public static void main(String[] args) {
        int[][] array = {
                {95, 86},               // array[0]
                {83, 92, 96},           // array[1]
                {78, 83, 93, 87, 88}    // array[2]
        };

        int sum = 0;
        double avg = 0.0;

        int count = 0; // 항목수 누적 변수
        for (int i=0; i<array.length; i++) {
            for (int j=0; j<array[i].length; j++) {
                sum += array[i][j];
                count++;
            }
        }

        avg = (double) sum / count;


        System.out.println("sum: " + sum);
        System.out.println("avg: " + avg);
    }
}
