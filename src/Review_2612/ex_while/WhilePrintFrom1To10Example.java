package Review_2612.ex_while;

public class WhilePrintFrom1To10Example {

    public static void main(String[] args) {
        int i = 1;

        // i가 10보다 작거나 같을때 반복해라, 10이상이면 반복안함.
        while(i <= 10) {
            System.out.println(i);
            i++;    // `⚠️이거 없으면 무한 루프!!
        }
    }
}
