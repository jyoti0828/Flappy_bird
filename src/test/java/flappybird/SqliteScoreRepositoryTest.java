package flappybird;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class SqliteScoreRepositoryTest {
    @TempDir
    Path dir;

    @Test
    void keepsScoresSortedAcrossRestarts() throws Exception {
        Path db = dir.resolve("scores.db");
        ScoreRepository first = new SqliteScoreRepository(db);
        first.save(3);
        first.save(10);
        first.save(7);
        assertEquals(List.of(10, 7), new SqliteScoreRepository(db).top(2));
    }
}
