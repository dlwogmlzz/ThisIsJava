package Review_2612.verify.ifforetc;

/* 중첩 for문을 이용해서 방정식 【4x + 5y = 60】의 모든 해를 구해서 (x, y) 형태로 출력해라, 단 x와 y는 10이하의 자연수이다.*/
public class Exercise05 {

    public static void main(String[] args) {
        for (int x=1; x<=10; x++) { // 1부터 10까지의 자연수를 의미
            for (int y=1; y<=10; y++) { // 1부터 10까지의 자연수를 의미
                if( (4*x + 5*y) == 60) {    // x와 y에 들어갈 값은??
                    System.out.println("(" + x + "," + y + ")");
                }
            }
        }
    }
}
