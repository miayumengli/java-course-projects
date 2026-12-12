/* miayumengli
 * Data Structures
 * 
 * THOUGHT QUESTIONS
 * 1. Start with 3 coins and keep "flipping" the coin with a 50%-50% chance. If it lands
 *    heads, add a coin and flip again; if it lands tails, stop.
 *    The probability halves with each added coin: 100% / (Math.pow(2, numCoins - 2)).
 *    This does not affect the choice of the underlying data structure (int[] coin still
 *    works) since the number of coins is determined before initializing the array.
 * 
 * 2. To avoid generating games that are immediate wins, the program can avoid adding a
 *    coin to the first (i.e. leftmost) slot of the board when initializing the board.
 *    
 *    To ensure the game has the possibility of at least n moves before it ends,
 *    the program can use the coin initial positions and coin number.
 *    The number of moves it takes to move one coin is pos - (coinNum - 1).
 *    If we calculate the number of moves using the above equation for all of the coins
 *    and sum up the values, we get the max number of moves n that the game can last.
 *    Then, if the sum is less than n, we can keep generating new boards until
 *    one requires at least n moves.
 *    
 * 3. If there is only one coin not in position (i.e. there exists one move that wins
 *    the game), then the computer can suggest the player to move the coin all the way 
 *    to the goal position so that the player wins.
 *    Ex: 1 2 3 _ _ _ 4 -> computer suggests user to move coin 4 three spaces to the
 *                         left, allowing them to win.
 *                         
 * 4. First, check if the game can be won with one move, and perform that move if true.
 *    If not, look for the coin with the smallest value of coinNum that has an empty slot 
 *    on its left (i.e. coin[pos-1] == 0). Then move the coin one slot to its left.
 *    
 * 5. Not significantly. Instead of marking an invalid move when the user tries to skip over
 * 	  a coin, the program will check if the goal slot (i.e. the slot the user wants to 
 *    move the coin to with a certain numSpaces) is empty and exists on the board or not. 
 *    If it is empty, then move the coin there. 
 */ 

import java.util.Scanner;

public class SilverDollar{
	
	// players 1 and 2
	public static int playerNum = 1;
	
	// print out board
	public static void printBoards(int numBoards, int boardSize, int[] coin) {
	
		int coinNum = 1;
		
		System.out.println();
		
		// print top row of stars
		for(int i = 0; i < numBoards * (boardSize-1) + 1; i++) {
			System.out.print("* ");
		}
		System.out.println();
		
		for(int i = 0; i < boardSize-2; i++) {
			System.out.print("*");
			for (int k = 0; k < numBoards; k++) {
				for(int j = 0; j < 2*boardSize - 3; j++) {
					// if the location in the board slot is in the center and
					// if coin array indicates the slot is full, then print the coin number in the slot
					if(j == boardSize-2 && i == (int)(boardSize/2-1) && coin[k] == 1) {
						System.out.print(coinNum++);
					}
					// if slot is empty, then don't print a coin number
					else { 
						System.out.print(" ");
					}
				}
				System.out.print("*");
			}
			System.out.println();
		}
		
		// print bottom row of stars
		for(int i = 0; i < numBoards * (boardSize-1) + 1; i++) {
			System.out.print("* ");
		}
	}
	
	// randomly distribute coins when creating board
	// creates an array of integers to store locations of coins
	// coin[pos] is 1 when there is a coin at pos; otherwise, it is 0
	public static int[] startCoin(int numCoins, int numBoards) {
		int[] coin = new int[(int) numBoards];
		for(int i = 0; i < numCoins; i++) {
			int pos = (int) (Math.random() * (numBoards - 1)) + 1;
			while(coin[pos] != 0) {
				pos = (int) (Math.random() * (numBoards - 1)) + 1;
			}
			coin[pos] = 1;
			
		}
		
		return coin;
		
	}
	
	// checks if certain position on board has coin
	public static boolean isFull(int[] coin, int coinPos) {
		return coin[coinPos] == 1;
	}
	
	// try to move a certain coin a certain number of spaces
	// this method returns true and moves coin if it can be moved
	// otherwise, the method returns false and does not move coin
	public static boolean moveCoin(int[] coin, int coinNum, int numSpaces) {
		// automatically does not proceed if number of spaces is invalid
		if(numSpaces <= 0) {
			return false;
		}
		int slot = findSlot(coin, coinNum);
		for(int i = slot-1; i >= slot-numSpaces; i--) {
			// check if any of the slots the coin moves to is already occupied
			if(i < 0 || isFull(coin, i)) {
				return false;
			}
			
		}
		
		// update original coin slot to be empty and new coin slot to be full
		coin[slot] = 0;
		coin[slot - numSpaces] = 1;
		
		// switch player number for next move
		playerNum = 3 - playerNum;
		
		return true;
	}
	
	// find slot number in the coin array of a certain coin
	public static int findSlot(int[] coin, int coinNum) {
		int count = 0;
		for(int i = 0; i < coin.length; i++) {
			if(coin[i] == 1) {
				count++;
				if(count == coinNum) {
					return i;
				}
			}
		}
		
		// if slot not found
		return -1;
	}
	
	// when all coins are moved to the very left of the board
	public static boolean gameOver(int[] coin, int numCoins) {
		for(int i = 0; i < numCoins; i++) {
			if (coin[i] == 0) {
				return false;
			}
		}
		return true;
	}
	

	public static void main(String[] args) { 
		Scanner s = new Scanner(System.in);
		
		// initialize variables
		int numBoards = (int)(Math.random() * 5) + 4;
		int boardSize = 5;
		int numCoins = (int)((Math.random()) * (numBoards-3) + 3);
		
		System.out.println("WELCOME TO THE SILVER DOLLAR GAME");
		
		System.out.println("* numBoards = " + numBoards);
		System.out.println("* boardSize = " + boardSize);
		System.out.println("* numCoins = " + numCoins);
		
		int[] coin = startCoin(numCoins, numBoards);

		while(gameOver(coin, numCoins) == false) {

			printBoards(numBoards, boardSize, coin);
			System.out.println();
			System.out.println();
			
			System.out.print("Player " + playerNum + ", enter a coin you want to move: ");
			int coinNum = s.nextInt();
			System.out.print("Player " + playerNum + ", enter the number of spaces you want it to move left: ");
			int numSpaces = s.nextInt();
			
			boolean moved = moveCoin(coin, coinNum, numSpaces);
			if(moved == false) {
				System.out.println("illegal move, try again");
			}
			
		}

		printBoards(numBoards, boardSize, coin);
		System.out.println();
		System.out.println();
		
		// when game is over
		playerNum = 3 - playerNum;
		System.out.println("PLAYER " + playerNum + " WINS!");
		
		
		
	}
}
