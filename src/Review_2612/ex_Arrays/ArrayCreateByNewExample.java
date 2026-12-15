package Review_2612.ex_Arrays;

public class ArrayCreateByNewExample {

    public static void main(String[] args) {
        int[] arr1 = new int[3];
        for (int i=0; i<3; i++) {
            System.out.println("arr1[" + i + "]:" + arr1[i]);
        }
        System.out.println();

        // 배열에 int값을 넣음
        arr1[0] = 10;
        arr1[1] = 30;
        arr1[2] = 80;

        for (int i=0; i<3; i++) {
            System.out.println("arr1[" + i + "]:" + arr1[i]);
        }
        System.out.println();

        // double타입 배열 생성
        double[] arr2 = new double[3];

        for (int i=0; i<3; i++) {
            System.out.println("arr2[" + i + "]:" + arr2[i]);
        }
        System.out.println();

        // 배열에 double값을 넣음
        arr2[0] = 0.1;
        arr2[1] = 0.3;
        arr2[2] = 0.8;

        for (int i=0; i<3; i++) {
            System.out.println("arr2[" + i + "]:" + arr2[i]);
        }

        System.out.println();

        String[] arr3 = new String[3];
        for (int i=0; i<3; i++) {
            System.out.println("arr3[" + i + "]:" + arr3[i]);
        }

        System.out.println();

        // 배열에 double값을 넣음
        arr3[0] = "1월";
        arr3[1] = "3월";
        arr3[2] = "8월";

        for (int i=0; i<3; i++) {
            System.out.println("arr3[" + i + "]:" + arr3[i]);
        }

    }
}
