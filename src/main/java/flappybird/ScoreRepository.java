package flappybird;

import java.util.List;

public interface ScoreRepository {
    void save(int score);

    /** Highest scores first. */
    List<Integer> top(int limit);

    ScoreRepository NONE = new ScoreRepository() {
        public void save(int score) { }
        public List<Integer> top(int limit) { return List.of(); }
    };
}
