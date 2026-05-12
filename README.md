# Connect 4 Game 🔴🟡

A classic Connect 4 game built with Java Swing, featuring drag-and-drop gameplay and smooth animations.

## Getting Started

### Run the Game

1. **Clone the repository**
   ```bash
   git clone https://github.com/serapeon/connect4-game.git
   cd connect4-game
   ```

2. **Compile and run**
   ```bash
   javac -cp src src/c4/ui/*.java src/c4/forms/*.java src/c4/process/*.java
   java -cp src c4.ui.T4
   ```

## How to Play

1. Drag pieces from the panel to any column
2. Pieces will drop to the lowest available position
3. Get four pieces in a row (horizontally or vertically) to win
4. Click "New Game" to restart

## Project Structure

```
src/c4/
├── ui/          # User interface components
├── forms/       # Game pieces (Ring, Square)
└── process/     # Core game logic and grid management
```

Built with Java Swing | (https://github.com/serapeon)

## License
This project is licensed under the [MIT License](LICENSE). You are free to use, modify, and distribute this code, provided the original copyright notice is retained.