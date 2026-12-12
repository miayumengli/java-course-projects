# java-course-projects

Two projects from a Data Structures and Advanced Programming course, written in Java.

## Hangman

**The assignment.** Build a graphical version of Hangman that responds to mouse and keyboard events, using the objectdraw library. The lab was done bottom-up: first draw the man one body part per click, then add the gallows, then the game logic, and finally extensions of my own choosing. It also asked for written answers to three thought questions about objectdraw (mouse events, the `Rect` class, and `hide` vs `removeFromCanvas`).

**How it plays.** Player 1 types a secret word, then Player 2 guesses letters with the keyboard. Each wrong guess adds a part to the man on the gallows; after six wrong guesses the game is lost.

**Extensions I added:**
- The incorrect letters guessed so far are shown at the top of the window.
- Guessing a letter twice shows a "You already guessed" warning instead of costing a turn.
- A face image (`deadface.png`, drawn with objectdraw's `VisibleImage`) appears when the man is hanged.
- After a game, the other player can press **r** for a rematch.

| File | What it does |
|---|---|
| `Hangman/src/Hangman.java` | The game: word entry, guessing, display of the puzzle and wrong letters. The thought-question answers are in the comment at the top |
| `Hangman/src/Gallows.java` | Draws the gallows |
| `Hangman/src/Man.java` | Draws the man one body part at a time |
| `Hangman/src/deadface.png` | Face shown when the game is lost |

The graphics use the objectdraw library, which is not included here. Download `objectdraw.jar` (it is distributed for teaching with the book *Java: An Eventful Approach*), then compile and run from `Hangman/src`:

```powershell
cd Hangman/src
javac -cp "path\to\objectdraw.jar" *.java
java -cp "path\to\objectdraw.jar;." Hangman
```

On macOS or Linux, use `:` instead of `;` in the class path.

## Silver Dollar

**The assignment.** Write a program to play the Silver Dollar Game, practising arrays or vectors. Coins sit on a strip of squares. Two players take turns moving one coin to the left, any number of squares, but a coin can't pass another coin and a square holds at most one coin. The goal is to pack all the coins into the leftmost squares, and the player who makes the last move wins. The computer sets up a random strip with at least three coins, shows the board, checks every move, and declares the winner. The lab also asked five thought questions: choosing game sizes at random, avoiding games that are won immediately, giving hints, a computer player, and a variant where coins may pass each other.

**My version** stores the strip as an `int[]` (1 = coin, 0 = empty), numbers the coins from left to right, and asks each player for a coin number and how many squares to move it. Illegal moves are rejected and the player is asked again. The thought-question answers are in the comment at the top of the file.

| File | What it does |
|---|---|
| `SilverDollar/src/SilverDollar.java` | Board setup, move checking, turns and the win check |

It needs only the standard Java library:

```powershell
cd SilverDollar/src
javac SilverDollar.java
java SilverDollar
```

## Credits

- The Hangman lab and its starter code (the outline of `Gallows.java` and `Man.java`, with TODOs that I completed) were provided by the course instructor.
- The objectdraw library was developed by Kim Bruce, Andrea Danyluk and Tom Murtagh at Williams College.
- The Silver Dollar Game lab is from Duane A. Bailey, *Java Structures: Data Structures in Java for the Principled Programmer*, Chapter 3 (Vectors), Laboratory 3.10.
