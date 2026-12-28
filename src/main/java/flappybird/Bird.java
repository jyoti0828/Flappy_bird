package flappybird;

public class Bird extends Entity {
    private static final int GRAVITY = 1;
    private static final int JUMP_VELOCITY = -9;
    private int velocityY;

    Bird(int x, int y) {
        super(x, y, 34, 24);
    }

    void flap() {
        velocityY = JUMP_VELOCITY;
    }

    void update() {
        velocityY += GRAVITY;
        y = Math.max(y + velocityY, 0);
    }

    public int velocityY() { return velocityY; }
}
