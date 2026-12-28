package flappybird;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        ScoreRepository scores = openScores();
        SwingUtilities.invokeLater(() -> {
            GameModel model = new GameModel(new Random());
            GamePanel panel = new GamePanel(model, scores);
            new InputController(panel);

            JFrame frame = new JFrame("Flappy Bird");
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            panel.requestFocusInWindow();
            panel.start();
        });
    }

    /** Falls back to no saving if the database cannot be opened, so the game still runs. */
    private static ScoreRepository openScores() {
        try {
            Path dir = Path.of(System.getProperty("user.home"), ".flappybird");
            Files.createDirectories(dir);
            return new SqliteScoreRepository(dir.resolve("scores.db"));
        } catch (Exception e) {
            System.err.println("Leaderboard unavailable: " + e.getMessage());
            return ScoreRepository.NONE;
        }
    }
}
