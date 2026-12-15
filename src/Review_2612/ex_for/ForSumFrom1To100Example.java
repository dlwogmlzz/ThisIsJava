package Review_2612.ex_for;

public class ForSumFrom1To100Example {
    public static void main(String[] args) {
        int sum = 0;
        int i = 0;

        for(i=1; i<=100; i++) { // for문 안의 변수는 밖에서 사용할수 없기 때문에, 처음에 변수 초기화를 해주고, for안에는 타입 빼고 변수와 초기화된 값만 넣음.
//            sum = sum + i;
            sum += i;
        }
        System.out.println("1~" + (i-1) + "까지의 합: " + sum);
    }
}
