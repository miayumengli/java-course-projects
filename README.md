# java-course-projects

Two projects from a Data Structures course, written in Java.

## Hangman

A two-player Hangman game with a graphical window. Player 1 types a secret word, then Player 2 guesses letters with the keyboard. Each wrong guess adds a part to the man on the gallows; after six wrong guesses the game is lost and a "dead" face appears.

| File | What it does |
|---|---|
| `Hangman/src/Hangman.java` | The game: word entry, guessing, display of the puzzle and wrong letters |
| `Hangman/src/Gallows.java` | Draws the gallows |
| `Hangman/src/Man.java` | Draws the man one body part at a time |
| `Hangman/src/deadface.png` | Face shown when the game is lost |

The graphics use the **objectdraw** library, which is not included here. Download `objectdraw.jar` (it is distributed for teaching with the book *Java: An Eventful Approach*), then compile and run from `Hangman/src`:

```powershell
cd Hangman/src
javac -cp "path\to\objectdraw.jar" *.java
java -cp "path\to\objectdraw.jar;." Hangman
```

On macOS or Linux, use `:` instead of `;` in the class path.

## Silver Dollar

A text version of the Silver Dollar coin game for two players. Coins sit on a strip of squares. Players take turns moving one coin any number of squares to the left, without jumping over or landing on another coin. The player who makes the last possible move wins.

| File | What it does |
|---|---|
| `SilverDollar/src/SilverDollar.java` | Board setup, move checking, turns and the win check |

It needs only the standard Java library:

```powershell
cd SilverDollar/src
javac SilverDollar.java
java SilverDollar
```

Each source file starts with answers to the course's thought questions.
