import objectdraw.*;

public class Man {
	protected FramedOval head;
	protected Line neck;
	protected Line leftArm;
	protected Line rightArm;
	protected Line leftLeg;
	protected Line rightLeg;
	protected DrawableInterface[] bodyParts;
	
	protected static final int MAX_INCORRECT = 6;
	protected static final int HEAD_SIZE = 80;
	protected static final int BODY_SIZE = 80;
	protected static final int ARM_LENGTH = 50;
	
	protected int numIncorrect;

	public Man(double xPos, double yPos, DrawingCanvas canvas) {
		double add = Math.pow(Math.pow(ARM_LENGTH, 2)/2, 0.5);
		
		head = new FramedOval(xPos, yPos, HEAD_SIZE, HEAD_SIZE, canvas);
		neck = new Line(xPos + HEAD_SIZE/2, yPos + HEAD_SIZE, xPos + HEAD_SIZE/2, yPos + HEAD_SIZE + BODY_SIZE, canvas);
		leftArm = new Line(xPos + HEAD_SIZE/2, yPos + HEAD_SIZE * 1.5, xPos + HEAD_SIZE/2 - add, yPos + HEAD_SIZE * 1.5 - add, canvas);
		rightArm = new Line(xPos + HEAD_SIZE/2, yPos + HEAD_SIZE * 1.5, xPos + HEAD_SIZE/2 + add, yPos + HEAD_SIZE * 1.5 - add, canvas);
		leftLeg = new Line(xPos + HEAD_SIZE/2, yPos + HEAD_SIZE + BODY_SIZE, xPos + HEAD_SIZE/2 - add, yPos + HEAD_SIZE + BODY_SIZE + add, canvas);
		rightLeg = new Line(xPos + HEAD_SIZE/2, yPos + HEAD_SIZE + BODY_SIZE, xPos + HEAD_SIZE/2 + add, yPos + HEAD_SIZE + BODY_SIZE + add, canvas);
		
		bodyParts = new DrawableInterface[6];
		bodyParts[0] = head;
		bodyParts[1] = neck;
		bodyParts[2] = leftArm;
		bodyParts[3] = rightArm;
		bodyParts[4] = leftLeg;
		bodyParts[5] = rightLeg;
		
		this.clear();
		
		/* TODO: Initialize all of the man's body parts.
		 * Then, use the clear method to hide them all. 
		 * The given (xPos, yPos) specifies the coordinates
		 * for the top of the man's head.
		 */
	}
	
	public void clear() {
		/* TODO: Hide all of the man's body parts */
		for(int i = 0; i < 6; i ++) {
			bodyParts[i].hide();
		}
	}
	
	public void hang() {
		/* TODO: Hang the man */
		if (isAlive()) {
			bodyParts[numIncorrect].show();
			numIncorrect ++ ;
		}
	}
	
	public boolean isAlive() {
		/* TODO: Return true if the man is not fully
		 * hanged.  Otherwise, return false. 
		 */
		return numIncorrect < MAX_INCORRECT;
	}
	
}
