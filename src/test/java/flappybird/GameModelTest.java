package flappybird;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.Test;

class GameModelTest {
    private GameModel playing() {
        GameModel m = new GameModel(new Random(1));
        m.start();
        return m;
    }

    @Test
    void gravityPullsBirdDownAndFlapLiftsIt() {
        GameModel m = playing();
        int y = m.bird().y();
        m.tick();
        assertEquals(y + 1, m.bird().y());
        m.flap();
        m.tick();
        assertTrue(m.bird().y() < y);
    }

    @Test
    void birdCannotGoAboveTheCeiling() {
        GameModel m = playing();
        for (int i = 0; i < 40; i++) {
            m.flap();
            m.tick();
        }
        assertEquals(0, m.bird().y());
    }

    @Test
    void fallingOffTheScreenEndsTheGame() {
        GameModel m = playing();
        for (int i = 0; i < 100; i++) m.tick();
        assertEquals(GameState.GAME_OVER, m.state());
    }

    @Test
    void hittingAPipeEndsTheGame() {
        GameModel m = playing();
        m.addPipes(m.bird().x(), 0); // top pipe covers the bird
        m.tick();
        assertEquals(GameState.GAME_OVER, m.state());
    }

    @Test
    void passingAPairScoresExactlyOnce() {
        GameModel m = playing();
        m.addPipes(-20, -360); // gap around the bird, right edge just ahead of it
        m.tick();
        m.tick();
        assertEquals(1, m.score());
    }

    @Test
    void offScreenPipesAreRemoved() {
        GameModel m = playing();
        m.addPipes(-Pipe.WIDTH, -360);
        m.tick();
        assertTrue(m.pipes().isEmpty());
    }

    @Test
    void speedRisesEveryTwentyPointsUpToACap() {
        assertEquals(4, GameModel.speedFor(19));
        assertEquals(5, GameModel.speedFor(20));
        assertEquals(7, GameModel.speedFor(60));
        assertEquals(7, GameModel.speedFor(500));
    }

    @Test
    void landscapeSpawnsPipesAtTheWiderEdge() {
        GameModel m = new GameModel(new Random(1));
        m.toggleOrientation();
        m.start();
        for (int i = 0; i < GameModel.TICKS_PER_PIPE; i++) {
            if (Autopilot.shouldFlap(m)) m.flap();
            m.tick();
        }
        assertEquals(GameModel.LANDSCAPE_WIDTH - 4, m.pipes().get(0).top().x());
    }

    @Test
    void pauseFreezesTheGame() {
        GameModel m = playing();
        m.togglePause();
        int y = m.bird().y();
        m.tick();
        assertEquals(y, m.bird().y());
    }

    @Test
    void autopilotGetsPastPipes() {
        GameModel m = playing();
        for (int i = 0; i < 3000 && m.state() == GameState.PLAYING; i++) {
            if (Autopilot.shouldFlap(m)) m.flap();
            m.tick();
        }
        assertTrue(m.score() >= 5, "score was " + m.score());
    }
}
