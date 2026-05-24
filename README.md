# 🐦 Flappy Bird — Java Edition

## A desktop clone of the classic Flappy Bird game, built entirely in Java. Press space or click to keep the bird airborne, dodge the pipes, and beat your high score!

## 📸 Preview

> 📸 Preview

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

- 🐦 Smooth bird physics with gravity and jump mechanics
- 🌿 Randomly generated pipe obstacles
- 🏆 Real-time score tracking
- 💥 Collision detection
- 🔁 Restart on game over
- 🖥️ Runs entirely as a desktop Java application

---

## 🛠️ Tech Stack

| Technology           | Purpose                     |
| -------------------- | --------------------------- |
| **Java**             | Core language               |
| **Java Swing / AWT** | GUI rendering & game window |
| **VS Code**          | Development environment     |

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 8 or higher** — [Download here](https://www.oracle.com/java/technologies/downloads/)
- **VS Code** (optional) — [Download here](https://code.visualstudio.com/) with the [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)

Verify your Java installation:

```bash
java -version
javac -version
```

### Installation & Run

```bash
# 1. Clone the repository
git clone https://github.com/jyoti0828/Flappy_bird.git
cd Flappy_bird

# 2. Compile the source files
javac -d bin src/*.java

# 3. Run the game
java -cp bin App
```

> **Using VS Code?** Open the project folder and click the **Run** button (▶) above the `main` method — no terminal needed.

---

## 🎮 How to Play

| Action          | Control               |
| --------------- | --------------------- |
| Jump            | `Space` / Mouse Click |
| Start / Restart | `Space` / Mouse Click |

- The bird falls continuously due to gravity — keep pressing to stay airborne.
- Fly through the gaps between the pipes without hitting them.
- Each pipe passed earns **+1 point**.
- Hitting a pipe or the ground ends the game.

---

## 📁 Project Structure

```
Flappy_bird/
├── src/        # Java source files (game logic, rendering, physics)
├── bin/        # Compiled .class output (auto-generated, do not edit)
└── README.md
```

---

## 🚧 Future Improvements

- [ ] Add sound effects and background music
- [ ] Persistent high score saving
- [ ] Difficulty levels (speed increases over time)
- [ ] Animated sprites for the bird and background
- [ ] Main menu screen

---

## 🤝 Contributing

Contributions are welcome! To get started:

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request

---
