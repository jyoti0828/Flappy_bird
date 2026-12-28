package flappybird;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Window;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/** Drawing and the frame loop. Game rules live in GameModel. */
public class GamePanel extends JPanel {
    private final GameModel model;
    private final ScoreRepository scores;
    private final Image background = load("/flappybirdbg.png");
    private final Image birdImage = load("/flappybird.png");
    private final Image topPipe = load("/toppipe.png");
    private final Image bottomPipe = load("/bottompipe.png");
    private List<Integer> leaders;
    private boolean autopilot;
    private boolean assisted; // runs that used the bot are not saved

    GamePanel(GameModel model, ScoreRepository scores) {
        this.model = model;
        this.scores = scores;
        this.leaders = scores.top(10);
        setPreferredSize(new Dimension(GameModel.WIDTH, GameModel.HEIGHT));
        setFocusable(true);
    }

    void start() {
        new Timer(1000 / 60, e -> step()).start();
    }

    private void step() {
        if (model.state() == GameState.PLAYING) {
            if (autopilot) {
                assisted = true;
                if (Autopilot.shouldFlap(model)) model.flap();
            }
            model.tick();
            if (model.state() == GameState.GAME_OVER) finishRun();
        }
        repaint();
    }

    private void finishRun() {
        if (!assisted && model.score() > 0) scores.save(model.score());
        leaders = scores.top(10);
    }

    /** Space or mouse click. */
    void primaryAction() {
        switch (model.state()) {
            case MENU -> { assisted = false; model.start(); }
            case PLAYING -> model.flap();
            case GAME_OVER -> model.reset();
            case PAUSED -> model.togglePause();
        }
    }

    void togglePause() { model.togglePause(); }

    void toggleOrientation() {
        model.toggleOrientation();
        if (model.width() == getPreferredSize().width) return;
        setPreferredSize(new Dimension(model.width(), GameModel.HEIGHT));
        Window window = SwingUtilities.getWindowAncestor(this);
        window.pack();
        window.setLocationRelativeTo(null);
    }

    void toggleAutopilot() { autopilot = !autopilot; }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        Bird bird = model.bird();
        draw(g, birdImage, bird);
        for (PipePair pair : model.pipes()) {
            draw(g, topPipe, pair.top());
            draw(g, bottomPipe, pair.bottom());
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 32));
        GameState state = model.state();
        if (state != GameState.MENU) g.drawString(String.valueOf(model.score()), 10, 35);
        if (!leaders.isEmpty()) g.drawString("Best: " + leaders.get(0), model.width() - 140, 35);

        g.setFont(new Font("Arial", Font.PLAIN, 20));
        if (autopilot) g.drawString("AUTOPILOT", 10, 60);
        if (state == GameState.MENU) {
            center(g, "Space or click to start", 320);
            center(g, "P: pause   A: autopilot", 350);
            center(g, "L: portrait / landscape", 380);
        } else if (state == GameState.PAUSED) {
            center(g, "Paused", 320);
        } else if (state == GameState.GAME_OVER) {
            center(g, "Game Over: " + model.score(), 120);
            center(g, "Top scores", 170);
            for (int i = 0; i < leaders.size(); i++) {
                center(g, (i + 1) + ".  " + leaders.get(i), 200 + i * 26);
            }
            center(g, "Space or click to continue", 500);
        }
    }

    /** Repeats the background, mirroring every other copy so the edges match. */
    private void drawBackground(Graphics g) {
        int w = GameModel.WIDTH;
        for (int i = 0; i * w < model.width(); i++) {
            int left = i * w;
            boolean mirrored = i % 2 == 1;
            g.drawImage(background, mirrored ? left + w : left, 0,
                    mirrored ? -w : w, GameModel.HEIGHT, null);
        }
    }

    private void draw(Graphics g, Image image, Entity e) {
        g.drawImage(image, e.x(), e.y(), e.width(), e.height(), null);
    }

    private void center(Graphics g, String text, int y) {
        g.drawString(text, (model.width() - g.getFontMetrics().stringWidth(text)) / 2, y);
    }

    private static Image load(String path) {
        return new ImageIcon(GamePanel.class.getResource(path)).getImage();
    }
}
