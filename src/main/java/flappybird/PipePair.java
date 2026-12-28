package flappybird;

/** A top and bottom pipe that move and score together. */
public class PipePair {
    static final int GAP = GameModel.HEIGHT / 4;

    private final Pipe top;
    private final Pipe bottom;
    private boolean passed;

    PipePair(int x, int topY) {
        top = new Pipe(x, topY);
        bottom = new Pipe(x, topY + Pipe.HEIGHT + GAP);
    }

    public Pipe top() { return top; }
    public Pipe bottom() { return bottom; }

    void moveBy(int dx) {
        top.moveBy(dx);
        bottom.moveBy(dx);
    }

    boolean hits(Entity e) {
        return e.intersects(top) || e.intersects(bottom);
    }

    /** True only the first time the bird gets past this pair. */
    boolean markPassedBy(Bird bird) {
        if (passed || bird.x() <= top.x() + top.width()) return false;
        passed = true;
        return true;
    }

    boolean isOffScreen() {
        return top.x() + top.width() < 0;
    }
}
