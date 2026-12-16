/*
 * File: CS106A_Breakout.java
 * --------------------------------------
 * The CS106A_Breakout class mimics the classic arcade game of
 * Breakout, which was invented by Steve Wozniak.
 * 
 * */

import acm.program.*;
import acm.graphics.*;
import acm.util.*;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class CS106A_Breakout extends GraphicsProgram 
{ 
	/** Width and height of application window in pixels */
	public static final int APPLICATION_WIDTH = 400;
	public static final int APPLICATION_HEIGHT = 600;
	
	/** Diimensions of game board (usually the same) */
	private static final int WIDTH = APPLICATION_WIDTH;
	private static final int HEIGHT = APPLICATION_HEIGHT;
	
	/** Dimensions of the paddle */
	private static final int PADDLE_WIDTH = 60;
	private static final int PADDLE_HEIGHT = 10;
	
	/** Offset of the paddle up from the bottom */
	private static final int PADDLE_Y_OFFSET = 30;
	
	/** Number of bricks per row */
	private static final int NBRICKS_PER_ROW = 10;
	
	/** Number of rows of bricks */
	private static final int NBRICK_ROWS = 10;
	
	/** Separation between bricks */
	private static final int BRICK_SEP = 4;
	
	/** Width of a brick */
	private static final int BRICK_WIDTH = 
		(WIDTH - (NBRICKS_PER_ROW -1) * BRICK_SEP) / NBRICKS_PER_ROW;
	
	/** Height of a brick */
	private static final int BRICK_HEIGHT = 8;
	
	/** Radius of the ball in pixels */
	private static final int BALL_RADIUS = 10;
	
	/** Offset of the top brick row from the top of view */
	private static final int BRICK_Y_OFFSET = 70;
	
	/** Number of turns */
	private static final int NTURNS = 3;
	
	GPoint pt = new GPoint(0,0);
	
	/** ENUMERATIONS */
	public enum Colors {
		
	}
	
	/** EXECUTION */
	public void run()
	{
		//10 by 10 so call the func 10 times from here changing 
		//the color every 2 times 
		//i neeed to make an exhaustive list of colors i can cycle 
		//through via the for loop
		layBricks();
	
	}
	
	
	private void layBricks()
	{
		Color[] colors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.BLUE};
		for (int i = 0; i < NBRICK_ROWS; i++){
			double y = (i == 0) ? BRICK_Y_OFFSET : (pt.getY() + BRICK_HEIGHT + BRICK_SEP);
			for (int j = 0; j < NBRICKS_PER_ROW; j++){
				double x = j * (BRICK_WIDTH + BRICK_SEP);
				Color brickColor = setBrickColorAtY(i);
				pt.setLocation(x,y);
				
				GRect newBrick = new GRect(pt.getX(), pt.getY(), BRICK_WIDTH, BRICK_HEIGHT);
				newBrick.setFillColor(brickColor);
				newBrick.setFilled(true);
				
				add(newBrick);
			}
		}
	}
	
	
	private Color setBrickColorAtY(int i)
	{
		switch (i) {
		case 0: case 1:
			return Color.red;
			
		case 2: case 3:
			return Color.orange;
			
		case 4: case 5:
			return Color.yellow;
			
		case 6: case 7:
			return Color.green;
			
		case 8: case 9:
			return Color.cyan;
			
		default:
			return Color.black;
		}
	}
}