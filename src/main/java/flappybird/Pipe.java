package flappybird;

public class Pipe extends Entity {
    static final int WIDTH = 64;
    static final int HEIGHT = 512;

    Pipe(int x, int y) {
        super(x, y, WIDTH, HEIGHT);
    }

    void moveBy(int dx) {
        x += dx;
    }
}
