package Review_2612.ex_break;

public class BreakOutterExample {

    public static void main(String[] args) {
//        for(char upper='A'; upper<='Z'; upper++) {
        Outter:for(char upper='A'; upper<='Z'; upper++) {

            for(char lower='a'; lower<='z'; lower++) {
                System.out.println(upper + "_" + lower);
                if(lower=='g') {
                    // break;  // 여기서 바깥쪽 for문도 종료시키려면 라벨을 붙인다.
                    break Outter;
                }
            }
        }
    }
}
