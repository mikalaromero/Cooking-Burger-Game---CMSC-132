package game;
import java.awt.Graphics;
public interface Element {
	//Interface represents an interactive game element displayed on screen; contains methods for rendering and user interaction
	/**@author Hansika Yan & Mikala Romero*/
	

	//renders the game element using the provided Graphics context brush.
	void paint(Graphics brush);
	
	//executes interaction logic when a player collides or interacts with this element.
	void onInteract();
	
	//checks if a specified Point falls within the boundaries of this element.
	boolean containsPoint(Point p);
	
	//updates the internal state, timers, or movement logic of this element.
	void update();
}
