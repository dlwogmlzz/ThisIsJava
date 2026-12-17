package Review_2612.field_initialize;

public class Korean {
    String nation = "대한민국";
    String name;
    String ssn;

    public Korean(String name, String ssn) {
        // name = n;
        // ssn = s;
        // name = name; // 이름이 같으면 매개변수로 인식해버림
        // ssn = ssn;   // 이름이 같으면 매개변수로 인식해버림
        this.name = name; // 필드(내)가 가지고 있는 name
        this.ssn = ssn;   // 필드(내)가 가지고 있는 ssn
    }
}
