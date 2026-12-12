import objectdraw.*;

public class Gallows {

	protected FilledRect base;
	protected FilledRect beam;
	protected FilledRect crossbeam;
	protected FilledRect rope;
	protected Man man;
	
	protected static final int BEAM_WIDTH = 10;
	protected static final int BASE_LENGTH = 100;

	
	public Gallows(double xPos, double yPos, DrawingCanvas canvas)
	{
		
		
		/* TODO: Initialize the instance variables that constitute the 
		 * frame of the gallows. The given (xPos, yPos) specifies the
		 * coordinates of the bottom left corner of the gallows.  
		 */
		man = new Man(xPos + BEAM_WIDTH * 16, yPos - BEAM_WIDTH * 25, canvas);
		base = new FilledRect(xPos, yPos, BASE_LENGTH, BEAM_WIDTH,canvas);
		beam = new FilledRect(xPos + BASE_LENGTH/2, yPos-300, BEAM_WIDTH, 300, canvas);
		crossbeam = new FilledRect(xPos + BASE_LENGTH/2, yPos-300-BEAM_WIDTH, BEAM_WIDTH * 15, BEAM_WIDTH, canvas);
		rope = new FilledRect(xPos + BASE_LENGTH/2 + BEAM_WIDTH * 15, yPos-300-BEAM_WIDTH, BEAM_WIDTH/2, 300 - BEAM_WIDTH * 24, canvas);
	}
	
	public void hang() {
		man.hang();
	}
	
	public boolean isAlive() {
		return man.isAlive();
	}
	
	public void clear() {
		/* TODO: Hide all of the elements of the 
		 * gallows, and clear the man.
		 */
		man.clear();
		base.hide();
		beam.hide();
		crossbeam.hide();
		rope.hide();
	}
}
