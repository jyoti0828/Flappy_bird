# 🐦 Flappy Bird — Java Edition

## A desktop clone of the classic Flappy Bird game, built entirely in Java. Press space or click to keep the bird airborne, dodge the pipes, and beat your high score!

## 📸 Preview

Experience the gameplay of the Flappy Bird Java clone below.

### Gameplay Screenshot 1

![Gameplay Preview 1](assets/preview_img1.png)

### Gameplay Screenshot 2

![Gameplay Preview 2](assets/preview_img2.png)

---

## 📖 About the Project

A Java-based recreation of the classic **Flappy Bird** game built to explore game development concepts such as physics simulation, collision detection, and Java GUI programming. The project was built as a learning exercise to explore Java GUI programming, game loops, physics simulation, and object-oriented design.

The game runs in a desktop window and faithfully replicates the core experience — a gravity-pulled bird, scrolling pipe obstacles, and an ever-increasing challenge.

---

## ✨ Features

- Gravity physics, collision detection and rising speed
- Top-10 leaderboard saved in SQLite (JDBC)
- Portrait and landscape views
- Pause and autopilot modes (bot runs are not saved)
- Game logic separated from Swing and covered by JUnit 5 tests
- GitHub Actions runs the build and tests on every push

---

## 🛠️ Tech Stack

Java 17, Swing/AWT, SQLite (JDBC), Maven, JUnit 5, GitHub Actions

---

## 🚀 Getting Started

You need JDK 17 or higher and Maven.

```
git clone https://github.com/jyoti0828/Flappy_bird.git
cd Flappy_bird
mvn package
java -jar target/flappybird.jar
```

Scores are stored in `~/.flappybird/scores.db`.

---

## 🎮 How to Play

| Action | Control |
| --- | --- |
| Start / Jump / Continue | `Space` or mouse click |
| Pause | `P` |
| Portrait / landscape (start screen) | `L` |
| Autopilot | `A` |

---

## 📁 Project Structure

```
src/main/java/flappybird/
  GameModel, GameState          rules and state (no Swing)
  Entity, Bird, Pipe, PipePair  game objects
  GamePanel, InputController    drawing and input
  ScoreRepository, SqliteScoreRepository
  Autopilot, App
src/main/resources/             images
src/test/java/flappybird/       tests
```

---

## 🚧 Future Improvements

- [ ] Sound effects
- [ ] Animated sprites
- [ ] Selectable difficulty levels

---

## 🤝 Contributing

Contributions are welcome! To get started:

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request

---
