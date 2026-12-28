package flappybird;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** All game rules. No Swing here, so it can be unit tested. One tick is one frame. */
public class GameModel {
    public static final int WIDTH = 360;
    public static final int LANDSCAPE_WIDTH = 960;
    public static final int HEIGHT = 640;
    static final int TICKS_PER_PIPE = 94; // about 1.5 s at 16 ms per tick

    private final Random random;
    private final List<PipePair> pipes = new ArrayList<>();
    private Bird bird;
    private int width = WIDTH;
    private GameState state;
    private int score;
    private int ticks;

    public GameModel(Random random) {
        this.random = random;
        reset();
    }

    public void reset() {
        bird = new Bird(width / 8, WIDTH / 2);
        pipes.clear();
        score = 0;
        ticks = 0;
        state = GameState.MENU;
    }

    /** Switches between portrait and landscape. Only allowed on the start screen. */
    public void toggleOrientation() {
        if (state != GameState.MENU) return;
        width = width == WIDTH ? LANDSCAPE_WIDTH : WIDTH;
        reset();
    }

    public int width() { return width; }

    public void start() {
        if (state == GameState.MENU) state = GameState.PLAYING;
    }

    public void flap() {
        if (state == GameState.PLAYING) bird.flap();
    }

    public void togglePause() {
        if (state == GameState.PLAYING) state = GameState.PAUSED;
        else if (state == GameState.PAUSED) state = GameState.PLAYING;
    }

    public void tick() {
        if (state != GameState.PLAYING) return;
        if (++ticks % TICKS_PER_PIPE == 0) spawnPipes();

        bird.update();
        int speed = speedFor(score);
        for (PipePair pair : pipes) {
            pair.moveBy(-speed);
            if (pair.markPassedBy(bird)) score++;
            if (pair.hits(bird)) state = GameState.GAME_OVER;
        }
        pipes.removeIf(PipePair::isOffScreen);
        if (bird.y() > HEIGHT) state = GameState.GAME_OVER;
    }

    static int speedFor(int score) {
        return 4 + Math.min(score / 20, 3);
    }

    private void spawnPipes() {
        int topY = (int) (-Pipe.HEIGHT / 4 - random.nextDouble() * (Pipe.HEIGHT / 2));
        addPipes(width, topY);
    }

    void addPipes(int x, int topY) {
        pipes.add(new PipePair(x, topY));
    }

    public Bird bird() { return bird; }
    public List<PipePair> pipes() { return Collections.unmodifiableList(pipes); }
    public GameState state() { return state; }
    public int score() { return score; }
}
