package Review_2612.ex_final;

public class PersonExample {

    public static void main(String[] args) {
        Person p1 = new Person("123456-1234567", "계백");

        System.out.println(p1.nation);
        System.out.println(p1.ssn);
        System.out.println(p1.name);

        //값을 바꾸려고 시도
        //p1.nation = "Japan";
        //p1.ssn = "654321-7654321";
        p1.name = "을지문덕";            // 일반 필드는 언제든지 값을 바꿀수 있다.
    }
}
