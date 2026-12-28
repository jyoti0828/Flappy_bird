package flappybird;

public abstract class Entity {
    protected int x;
    protected int y;
    private final int width;
    private final int height;

    protected Entity(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int x() { return x; }
    public int y() { return y; }
    public int width() { return width; }
    public int height() { return height; }

    /** Axis-aligned bounding box overlap. Touching edges do not count. */
    public boolean intersects(Entity other) {
        return x < other.x + other.width && x + width > other.x
                && y < other.y + other.height && y + height > other.y;
    }
}
