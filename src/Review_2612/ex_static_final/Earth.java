package Review_2612.ex_static_final;

public class Earth {
    static final double EARTH_RADIUS = 6400;
    static final double EARTH_SURFACE_AREA; // 초기화 안하면 에러, 그래서 초기화가 안된 상수는 static{}블록에서 초기화 해줘야 함.

    static {
        EARTH_SURFACE_AREA = 4 * Math.PI * EARTH_RADIUS * EARTH_RADIUS;
    }
}
