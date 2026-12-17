package Review_2612.ex_method_declaration;

public class Computer {
    int sum1(int[] values) {
        int sum = 0;
        for (int i=0; i<values.length; i++) {
            sum += values[i];
        }
        return sum;
    }

    int sum2(int ... values) { // 가변인자 ... int의 값이 여러개 들어올수 있다는 의미
        int sum = 0;
        for (int i=0; i<values.length; i++) {
            sum += values[i];
        }
        return sum;
    }
}
