package Review_2612.ex_enum;

public class EnumMethodExample {

    public static void main(String[] args) {
        Week today = Week.SUNDAY;
        String name = today.name();
        System.out.println(name);

        int ordinal = today.ordinal();  // today의 열거 상수의 선언을 한 순서.
        System.out.println(ordinal);

        Week day1 = Week.MONDAY;
        Week day2 = Week.WEDNESDAY;
        int result1 = day1.compareTo(day2);
        int result2 = day2.compareTo(day1);

        System.out.println(result1);
        System.out.println(result2);

        Week weekDay = Week.valueOf("SUNDAY"); // SUNDAY와 동일한 문자열을 가지고 있는 열거객체의 번지를 리턴해줌.
        if (weekDay == Week.SATURDAY || weekDay == Week.SUNDAY) {
            System.out.println("주말");
        } else {
            System.out.println("평일");
        }

        Week[] days = Week.values(); // Week타입이 참조하고 있는 열거 상수들이 참조하는 열거 객체들(번지)을 배열로 리턴함.
        for (Week day : days) {
            System.out.println(day);    // 열거 객체의 번지를 가지고 있음.
        }
    }
}
