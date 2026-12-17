package Review_2612.instance_member;


//this는 인스턴스 멤버에만 사용할수 있음
public class Car {
    //필드선언
    String model;
    int speed;

    Car(String model) {
        this.model = model; // 외부에서 받은 값을 인스턴스 멤버인 model에 저장.
    }

    void setSpeed(int speed) {
        this.speed = speed;
    }

    void run() {
        for (int i=10; i<=50; i+=10) {
            this.setSpeed(i);   // this.를 붙임으로서 Car객체안에 있는 setSpeed라는 메서드임을 명확히함.(this생략가능)
            System.out.println(this.model + "가 달립니다.(시속:" + this.speed + "km/h");
        }
    }
}
