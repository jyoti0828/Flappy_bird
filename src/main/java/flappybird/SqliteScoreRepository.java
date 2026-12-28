package flappybird;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SqliteScoreRepository implements ScoreRepository {
    private final String url;

    public SqliteScoreRepository(Path file) throws SQLException {
        url = "jdbc:sqlite:" + file;
        try (Connection c = DriverManager.getConnection(url); Statement s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS scores ("
                    + "id INTEGER PRIMARY KEY, score INTEGER NOT NULL, "
                    + "played_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP)");
        }
    }

    @Override
    public void save(int score) {
        try (Connection c = DriverManager.getConnection(url);
             PreparedStatement p = c.prepareStatement("INSERT INTO scores(score) VALUES (?)")) {
            p.setInt(1, score);
            p.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Could not save score: " + e.getMessage());
        }
    }

    @Override
    public List<Integer> top(int limit) {
        List<Integer> result = new ArrayList<>();
        try (Connection c = DriverManager.getConnection(url);
             PreparedStatement p = c.prepareStatement(
                     "SELECT score FROM scores ORDER BY score DESC, id LIMIT ?")) {
            p.setInt(1, limit);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) result.add(r.getInt(1));
            }
        } catch (SQLException e) {
            System.err.println("Could not read scores: " + e.getMessage());
        }
        return result;
    }
}
