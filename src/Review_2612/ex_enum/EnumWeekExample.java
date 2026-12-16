package Review_2612.ex_enum;

import java.util.Calendar;

public class EnumWeekExample {

    public static void main(String[] args) {

        Week today = null; // null로 초기화 가능

        // 열거 상수 대입

        Calendar cal = Calendar.getInstance(); // getInstance - 컴퓨터의 현재날짜를 Calendar로 만들어서 리턴해줌.
        int week = cal.get(Calendar.DAY_OF_WEEK); // Calendar의 참조 변수(cal)로 get메서드를 호출하면 오늘의 요일을 정수값으로 돌려준다.
        System.out.println(week);

        switch(week) {
            case 1:
                today = Week.SUNDAY;
                break;
            case 2:
                today = Week.MONDAY;
                break;
            case 3:
                today = Week.TUESDAY;
                break;
            case 4:
                today = Week.WEDNESDAY;
                break;
            case 5:
                today = Week.THURSDAY;
                break;
            case 6:
                today = Week.FRIDAY;
                break;
            case 7:
                today = Week.SATURDAY;
                break;
        }

        System.out.println("오늘 요일: " + today);

        if (today == Week.SUNDAY) { // false
            System.out.println("일요일은 축구를 합니다.");
        } else {
            System.out.println("공부를 합니다.");
        }
    }
}
