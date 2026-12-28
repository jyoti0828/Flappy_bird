package flappybird;

/** Simple heuristic bot: flap when falling near the bottom of the next gap. */
public final class Autopilot {
    private Autopilot() { }

    static boolean shouldFlap(GameModel model) {
        Bird bird = model.bird();
        int floor = GameModel.HEIGHT / 2 + 40;
        for (PipePair pair : model.pipes()) {
            if (pair.top().x() + pair.top().width() >= bird.x()) {
                floor = pair.bottom().y();
                break;
            }
        }
        return bird.velocityY() >= 0 && bird.y() + bird.height() >= floor - 12;
    }
}
