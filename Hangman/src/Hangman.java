/* miayumengli
 * Data Structures
 * 
 * THOUGHT QUESTIONS
 * 
 * 1. onMouseEnter is invoked when the mouse enters the WindowController's canvas
 *    onMouseExit is invoked when the mouse exists the WindowController's canvas
 *    onMouseMove is invoked when the mouse moves on the WindowController's canvas
 *    
 *    These methods would be useful for a canvas drawing app where a preview
 *    of the user's cursor is displayed as a circle and remains at the boundary
 *    of the canvas when the user's cursor leaves the canvas and resumes its
 *    movement/drawing when the user's cursor enters the canvas again.
 *    
 *    The onMouseMove method would also be useful for a cat-and-mouse game where
 *    if the user (the mouse) moves their cursor, they risk waking up a sleeping cat,
 *    who will then chase the mouse down and attack it.
 *    
 * 2. The Rect class is a superclass because it is being extended by the subclass
 *    FramedRect. The role of it as a superclass is to store all fundamental properties
 *    or methods associated with the rectangle shape in general, which will then be built
 *    upon in the individual FramedRect and FilledRect subclasses. 
 * 
 * 3. The removeFromCanvas method permanently removes an object from 
 *    the canvas and stops tracking it, while the hide method still
 *    keeps/tracks the object but makes it invisible to the user.
 *    Use removeFromCanvas with objects to be permanently deleted and no
 *    longer used. Use hide with objects to be temporarily hidden but still
 *    used and tracked.
 */


import java.awt.Color;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import objectdraw.*;
public class Hangman extends WindowController  implements KeyListener{
	
	protected String word = ""; // the user input puzzle word
	protected String guessed = ""; // guessed incorrect letters
	protected char[] letters; // array version of the user input puzzle word
	protected char[] puzzleLetters; // what is displayed on screen with "_" for unknown letters
	protected boolean setup;
	protected int lettersRemaining;
	protected int playerNum = 0; // players 1 and 2
	protected VisibleImage dead; // dead expression shows when the man has been hanged
		
	// GUI Elements
	protected Text label;
	protected Text wrong; // displays the incorrect guessed letters
	protected Text buttonText;
	protected Text already; // shows up if the user already guessed a letter
	protected Text puzzle;
	protected FramedRect button;
	protected Gallows gallows;
	protected boolean done; // whether game is done or not
	
	protected static final int WINDOW_SIZE = 600;
	protected static final int TEXT_OFFSET = 10;
	protected static final int PUZZLE_OFFSET = 120;
	protected static final int BUTTON_WIDTH = 200;
	protected static final int BUTTON_HEIGHT = 40;
	
	
    public void begin()
    {
            // get ready to handle key focuses
            requestFocus();
            addKeyListener(this);
            canvas.addKeyListener(this);
            
            Image image = getImage("deadface.png");
            dead = new VisibleImage(image, 335, 150, canvas);
            dead.setSize(80, 80);
            dead.hide();
            
            
            // set up the GUI for Player to enter the target word.
            label = new Text("Player " + getPlayerNum() + ", please enter a word.", TEXT_OFFSET, TEXT_OFFSET, canvas);
            label.setFontSize(20);
            
            wrong = new Text("Guessed letters: ", TEXT_OFFSET,TEXT_OFFSET+30,canvas);
            wrong.setFontSize(20);
            wrong.hide();
            
            already = new Text("You already guessed ", WINDOW_SIZE/2, 430, canvas);
            already.setFontSize(20);
            already.setColor(Color.RED);
            already.hide();
            
            
            setup = true;
            
            button = new FramedRect(
            		WINDOW_SIZE/2 - BUTTON_WIDTH/2,
            		WINDOW_SIZE/2 - BUTTON_HEIGHT,
            		BUTTON_WIDTH,
            		BUTTON_HEIGHT,
            		canvas);
            button.setColor(Color.RED);
            button.hide();
            
            buttonText = new Text("Click when finished.", 
            		button.getX() + BUTTON_WIDTH/2, 
            		button.getY() + BUTTON_HEIGHT/2, 
            		canvas);
            buttonText.move(buttonText.getWidth()/-2.0, buttonText.getHeight()/-2.0);
            buttonText.hide();
            
            puzzle = new Text("Puzzle to Solve: ", WINDOW_SIZE/2, WINDOW_SIZE - PUZZLE_OFFSET, canvas);
            puzzle.setFontSize(30);
    		puzzle.moveTo(WINDOW_SIZE/2-puzzle.getWidth()/2, puzzle.getY());

    }
 
    
    // Required by KeyListener Interface.
    public void keyPressed(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}
    
    public void keyTyped(KeyEvent e)
    {
    	if(done) { // if game is finished
    		if(e.getKeyChar() == 'r') {
    			reset();
    		}
    	} else if(setup) { // if game just started
    		
    		if(word.isEmpty()) puzzle.setText("Puzzle to Solve: ");
            label.setText("Player " + getPlayerNum() + ", please enter a word.");
    		char letter = e.getKeyChar();
    		done = false;
    		
    		if (Character.isLetter(letter)) { // define the puzzle based on the letters the user inputs
    			word += letter;
    			
    			puzzle.setText(puzzle.getText() + " _");
	    		
	    		puzzle.moveTo(WINDOW_SIZE/2-puzzle.getWidth()/2, puzzle.getY());
	    		
	    		// show button once at least one letter has been typed to proceed to game
	    		if(word.length() == 1) {
	    			button.show();
	    			buttonText.show();
	    		}
    		} else if (e.getExtendedKeyCode() == KeyEvent.VK_BACK_SPACE && ! word.isEmpty()) { // delete a letter
    			word = word.substring(0,word.length()-1);
    			puzzle.setText("Puzzle to Solve: " + puzzle.getText().substring(17,puzzle.getText().length()-2));
    			puzzle.moveTo(WINDOW_SIZE/2-puzzle.getWidth()/2, puzzle.getY());
    			
    			if(word.length() == 0) {
	    			button.hide();
	    			buttonText.hide();
	    		}
    		}
    		
    	} else if (gallows.isAlive()){ 
    		// if the guessed letter has not already been guessed 
    		if(guessed.indexOf(e.getKeyChar()) < 0) {
    			already.hide();
	    		char guessedLetter = (e.getKeyChar());
	    		guessed += guessedLetter;
	    		
	    		if (word.indexOf(guessedLetter) >= 0) { // if the user correctly guessed one of the letters
	    			updateGuessWord(guessedLetter);
	    		} else { // if the user incorrectly guessed one of the letters
	    			gallows.hang();
	    			wrong.setText(wrong.getText() + Character.toUpperCase(guessedLetter));
	    			
	    			// if the user has already used up all of their tries, then game ends
	    			if(!gallows.isAlive()) {
	    				label.setText("Game over! Player " + getPlayerNum() + " wins.");
	    				dead.show();
	   					puzzle.setText("The word was: " + word.toUpperCase());
	   					wrong.setText("Player " + (3-getPlayerNum()) + ", press [r] for a rematch");
	   					done = true;    				
	   				}
	 
	    		}
    		} else { // if the guessed letter has already been guessed
    			already.setText("You already guessed " + guessed.substring(guessed.length()-1).toUpperCase());
        		already.moveTo(WINDOW_SIZE/2-already.getWidth()/2, 430);
    			already.show();
    		}
    	}
    	
    } 
    


    
    public void onMousePress(Location point) {
    	// button to start the game
    	// shows the gallows and allows player to start guessing letters
    	if (button.contains(point) && !button.isHidden() && ! word.isEmpty()) {
    		setup = false;
    		
    		button.hide();
    		buttonText.hide();
    		
    		int opponent = getPlayerNum() + 1;
    		
            label.setText("Player " + opponent + ", please type a key to guess a letter.");
            wrong.show();
    		
    		letters = new char[word.length()];
    		
    		for(int j = 0; j < word.length(); j++) {
    			letters[j] = word.charAt(j);
    		}
    		
    		puzzleLetters = new char[letters.length];
    		
    		for(int i = 0; i < word.length(); i++) {
    			puzzleLetters[i] = '_'; 
    		}
    		lettersRemaining = letters.length;
    		
    		gallows = new Gallows(175, 400, canvas);
    		
    	}
    }
    
    // return player number
    public int getPlayerNum() {
    	return playerNum + 1;
    }
	
    
    public void updateGuessWord(char guessedLetter) {
    	puzzle.setText("Puzzle to Solve: ");
    	
    	// go through all puzzle letters and check if the guessed letter matches one of them
    	// if there is a match, then update the puzzle to show all instances of the guessed letter
    	for (int i = 0; i < letters.length; i++) {
    		
    		if(letters[i] == guessedLetter && puzzleLetters[i] == '_') {
    			puzzleLetters[i] = Character.toUpperCase(guessedLetter);
    			lettersRemaining--;
    			
    		}
    		puzzle.setText(puzzle.getText() + puzzleLetters[i] + " ");

    	}
    	
    	// if the puzzle is solved before the man is hanged
    	if (lettersRemaining == 0) {
    		label.setText("Congrats! You solved the puzzle. Enter a new word.");
			wrong.setText("Player " + getPlayerNum() + ", press [r] for a rematch");
			done = true;
    	}
    	
    	
    }
    
    public void reset() {
    	// restart game
    	dead.hide();
    	done = false;
    	word = "";
    	setup = true;
		gallows.clear();
		
		guessed = "";
        wrong.setText("Guessed letters: ");
		wrong.hide();
		
    	puzzle.setText("Puzzle to Solve: ");
		puzzle.moveTo(WINDOW_SIZE/2-puzzle.getWidth()/2, puzzle.getY());
        label.setText("Player " + getPlayerNum() + ", please enter a word.");
        

    }
    
    
    public static void main(String[] args) { 
        new Hangman().startController(WINDOW_SIZE, WINDOW_SIZE); 
	}
	
}
