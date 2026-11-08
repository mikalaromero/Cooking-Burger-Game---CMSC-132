package game;
import java.awt.Color;
import java.awt.Graphics;

//class represents the chef's spatula/hand controlled by keyboard inputs.
/**@author Hansika Yan & Mikala Romero*/

public class Player extends Polygon {
	private boolean forward; //up key
	private boolean backward; //down key
	private boolean left; //left key
	private boolean right; //right key
	
	private int pickupCooldown = 0;
	
	private IngredientElement carriedIngredient = null;
	  
	private final double stepSize = 5.0;
	
	public Player(Point[] shape, Point position, double rotation) {
		super(shape, position, rotation);
	}
	
	//setting movement keys:
	public void setForward(boolean forward) {
		this.forward = forward;
	}
	
	public void setBackward(boolean backward) {
	   	this.backward = backward;
	}
	
	public void setLeft(boolean left) {
	   	this.left = left;
	}
	
	public void setRight(boolean right) {
	   	this.right = right;
	}
	
	public void startPickupCooldown() { 
		pickupCooldown = 10; //1 second cool down from being able to pick up objects
	}
	
	//checks if cool down is over so player can pick up another ingredient
	public boolean canPickUp() { 
		return pickupCooldown <= 0 && carriedIngredient == null; 
	}
	
	
	public void tickCooldown() {
		if (pickupCooldown > 0) { 
			pickupCooldown--; 
		}
	}
	
	
	//allows for collided ingredient to be carried
	public IngredientElement getCarriedIngredient() {
		return carriedIngredient;
	}
	   
	public void setCarriedIngredient(IngredientElement ing) {
		this.carriedIngredient = ing;
	}
	
	//check if player has an ingredient
	public boolean isCarrying() {
		return carriedIngredient != null;
	}
	  
	  
	   /**
	    * Updates player location using standard 2D directional movement.
	    */
	   public void move() {
		   tickCooldown();//activating player cooldown method
		   
	       if (forward) {
	           position.y -= stepSize; //move up
	       }
	       if (backward) {
	           position.y += stepSize; //move down
	       }
	       if (left) {
	           position.x -= stepSize; //move left
	       }
	       if (right) {
	           position.x += stepSize; //move right
	       }
	      
	       //if an ingredient is in the players hand it positions it on top of spatula
	       if (carriedIngredient != null) {
	           carriedIngredient.position.x = this.position.x;
	           carriedIngredient.position.y = this.position.y - 15; //hold slightly above spatula
	       }
	      
	      
	   }
	   public void paint(Graphics brush) {
	       Point[] points = getPoints();
	       int[] xPoints = new int[points.length];
	       int[] yPoints = new int[points.length];
	       
	       for (int i = 0; i < points.length; i++) {
	           xPoints[i] = (int) points[i].x;
	           yPoints[i] = (int) points[i].y;
	       }
	       
	       brush.setColor(Color.BLUE);
	       brush.fillPolygon(xPoints, yPoints, points.length);
	      
	    //paints carried ingredient on top of player:
	       if (carriedIngredient != null) {
	           carriedIngredient.paint(brush);
	       }
	   }
	   
	   //detects if player collides with ingredient
	   public boolean collides(IngredientElement ing) {
	       if (ing == null) {
	           return false;
	       }
	       for (Point p : ing.getPoints()) {
	           if (this.contains(p)) {
	               return true;
	           }
	       }
	       for (Point p : this.getPoints()) {
	           if (ing.contains(p)) {
	               return true;
	           }
	       }
	       return false;
	   }
	  
	   //detects if player collides with tray
	   public boolean collides(TrayElement tray) {
	       if (tray == null) {
	           return false;
	       }
	       for (Point p : this.getPoints()) {
	           if (tray.containsPoint(p)) {
	               return true;
	           }
	       }
	       return false;
	   }
	   
	   //detects if player collides with trash
	   public boolean collides(TrashElement trash) {
			if (trash == null) {
				return false;
			}
			for (Point p : this.getPoints()) {
				if (trash.containsPoint(p)) {
					return true;
				}
			}
			return false;
		}
}
