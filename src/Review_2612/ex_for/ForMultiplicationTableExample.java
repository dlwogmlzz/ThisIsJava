package Review_2612.ex_for;

public class ForMultiplicationTableExample {
    public static void main(String[] args) {

        // 중첩for문
        for(int m=2; m<=9; m++) {
            System.out.println();
            System.out.println("**** " + m + "단 ****");
            for(int n=1; n<=9; n++) {
                System.out.println(m + " x " + n + " = " + (m*n));
            }
        }
    }
}
