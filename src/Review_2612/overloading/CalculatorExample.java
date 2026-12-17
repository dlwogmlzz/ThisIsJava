package Review_2612.overloading;

public class CalculatorExample {

    public static void main(String[] args) {
        Calculator myCalc = new Calculator();

        double result1 = myCalc.areaRectangle(10);             // 정사각형
        double result2 = myCalc.areaRectangle(10, 20);  // 직사각형

        System.out.println("정사각형의 넓이: " + result1);
        System.out.println("직사각형의 넓이: " + result2);
    }
}
