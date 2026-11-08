package game;
import java.awt.Color;
import java.awt.Graphics;

//This class represents all the clickable/collidable ingredient items on the kitchen counter
/**@author Hansika Yan & Mikala Romero*/

public class IngredientElement extends Polygon implements Element{
	private final String ingredientType;
	private final Color color;
	private boolean isPickedUp;

	public IngredientElement(Point[] shape, Point position, double rotation, String ingredientType, Color color) {
		super(shape, position, rotation);
	    this.ingredientType = ingredientType;
	    this.color = color;
	    this.isPickedUp = false;
	}
	
	//getters:
	public String getIngredientType() {
	    return ingredientType;
	}
	  
	public Color getColor() {
	   	return color;
	}
	
	public boolean isPickedUp() {
	    return isPickedUp;
	}
	
	@Override
	public boolean containsPoint(Point p) {
	    return this.contains(p);
	}
	
	@Override
	public void onInteract() {
		//marks element as picked up/attaches to spatula
	    this.isPickedUp = true;
	}
	
	//renders ingredients on screen using the defined shape points & color
	public void paint(Graphics brush) {
		Point[] points = getPoints();
	    int[] xPoints = new int[points.length];
	    int[] yPoints = new int[points.length];
	       
	    for (int i = 0; i < points.length; i++) {
	    	xPoints[i] = (int) points[i].x;
	        yPoints[i] = (int) points[i].y;
	    }
	       
	    brush.setColor(color);
	    brush.fillPolygon(xPoints, yPoints, points.length);
	      
	    //black outline
	    brush.setColor(Color.BLACK);
	    brush.drawPolygon(xPoints, yPoints, points.length);
	}
	  
	@Override
	public void update() {
		//rotates ingredient on counter
	    if (!isPickedUp()) {
	    	rotate(1);
	    }
	}
}
