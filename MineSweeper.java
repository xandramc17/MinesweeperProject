import javax.swing.*;
import java.util.*;
import java.awt.*;

public class MineSweeper { 
	static Block[][] board = new Block[10][10];
	
	public static void main(String[] args) { 
    		Random random = new Random();
    		Scanner reader = new Scanner(System.in);
    		
    		
    		int bombCount = 0, openSpaces = 88, userRow = -1, userCol = -1;
    		boolean didILose;
    		
    		for(int i = 0; i < board.length; i++) {
    			for(int j = 0; j < board[i].length; j++) {
    				board[i][j] = new Block(false);
    			}
    		}
    		
    		/*
    		 This while loop randomly place 12 bombs throughout the board
    		 */
    		
    		while(bombCount <= 12) {
    			int random1 = random.nextInt(10);
    			int random2 = random.nextInt(10);
    			if(board[random1][random2].checkIsBomb() == false) {
    				board[random1][random2].setBomb(true);
    				bombCount++;
    			}	
    		}
    	
    		/*
    		 * This section runs through each of the blocks in the board, checks if they are a bomb, if they are it 
    		 * leaves the block alone, if it is not, it checks all of the blocks around it in a circle and counts
    		 * the amount of bombs, then sets the value of the block to the amount of bombs around
    		 */
    		
    		for(int i = 0; i < board.length; i++) {
    			for(int j = 0; j < board[i].length; j++) {
    				int blockValue = getBombs(i,j,1);
    				board[i][j].setBlockValue(blockValue);
    			
    			}
    		}
    		//First output of board with nothing showing
    		printBoard(0,0);
    		
    		/*
    			User input for column and row to choose. calls printboard with those values and prints out that block
    			checks to see if the user selected a bomb and if so, ends the game, or if the user did not select 
    			a bomb, then it decreases the open spaces until the open spaces are 0 or the user selects a bomb	
    		*/
    		while(true) {
    			System.out.print("Enter a row: ");
    			userRow = reader.nextInt();
    			System.out.print("Enter a column: ");
    			userCol = reader.nextInt();
    			board[userRow][userCol].setMarked(true);
    			printBoard(userRow, userCol);
    			if(endgameCheck(userRow, userCol)) {
    				didILose = true;
    				break;
    			}
    			if(!board[userRow][userCol].checkIsBomb())
    				openSpaces--;
    			if(openSpaces == 0) {
    				didILose = false;
    				break;
    			}
    		}
    		System.out.println();
    		
    		//A check if the player lost the game or won
    		if(didILose) {
    			System.out.println("You lost!");
    		}
    		else
    			System.out.println("You won!");
    		
    		
    }
	/*
	 * This method checks to see if the player picked a bomb, and if they did, returns true else returns false
	 */
	public static boolean endgameCheck(int row, int col) {
		if(board[row][col].checkIsBomb() == true) {
			return true;
		}
		else return false;
	}
	
	/*    
	   This method prints out the Minesweeper board, a 10 by 10 2-D array with the bombs and numbers
	    hidden until the user inputs a guess
	*/
	
	public static void printBoard(int userRow, int userCol) {
		for(int i = 0; i <= 9; i++) {
			if(i == 0)
				System.out.print("   " + i + " ");
			else if(i <= 9)
				System.out.print(i + " ");

		}
		System.out.println();
		
		for(int m = 0; m < board.length; m++) {
			if(m <= 9)
				System.out.print(" " + m + " ");
			else
				System.out.print(m + " ");
			
			for(int q = 0; q < board[m].length; q++) {
				if(board[m][q].checkMark()) {
					System.out.print(board[m][q]);
				}
				else {
					
					System.out.print("- ");
				}
				
				
			}
			System.out.println();
		}
	}
	
	/*
	 * Get bombs checks around a block object to see how many bombs are around that object. It recursively
	 * checks each block around and adds it to a bomb counter, then returns the amount of bombs around it. 
	 */
    public static int getBombs(int row, int col, int round) {
    
    		int bombSum = 0;
    	
    		if (row > 9 || row < 0 || col > 9 || col < 0) {
    			return 0;
    		}
    		if (round == 1) {
    			if(board[row][col].checkIsBomb() == false) {
        			bombSum += getBombs(row, col + 1, 2);
        			bombSum += getBombs(row, col - 1, 2);
        			bombSum += getBombs(row + 1, col, 2);
        			bombSum += getBombs(row - 1, col, 2);
        			bombSum += getBombs(row + 1, col + 1, 2);
        			bombSum += getBombs(row + 1, col - 1, 2);
        			bombSum += getBombs(row - 1, col + 1, 2);
        			bombSum += getBombs(row - 1, col - 1, 2);
        			return bombSum;
        		}
    		}
    		return -1;
    		
    }
    
}

