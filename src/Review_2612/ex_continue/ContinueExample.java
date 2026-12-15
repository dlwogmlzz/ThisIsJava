package Review_2612.ex_continue;

public class ContinueExample {

    public static void main(String[] args) {
        for (int i=1; i<=10; i++) {
//            if(i%2 == 0) {      // 홀수만
            if(i%2 != 0) {      // 짝수만
                continue;
            }

            System.out.println(i);
        }
    }
}
