package Review_2612.verify.ifforetc;

public class Exercise04 {

    public static void main(String[] args) {
        while(true) {
            int num1 = (int)(Math.random()*6)+1;
            int num2 = (int)(Math.random()*6)+1;

            System.out.println("(" + num1 + "," + num2 + ")");
            if((num1 + num2) == 5) {    // 두수가 5일때 종료(break)
                break;
            }
        }
    }
}
