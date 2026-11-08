package game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

//represents a trash can where player can throw away an ingredient and reset a burger built wrong

/**@author Hansika Yan & Mikala Romero*/

public class TrashElement extends Polygon implements Element, Droppable{
	//creates trash can shape
	public TrashElement(Point[] shape, Point position, double rotation) {
		super(shape, position, rotation);
	}
	
	@Override
	public void paint(Graphics brush) {
		Point[] points = getPoints();
		int[] xPoints = new int[points.length];
		int[] yPoints = new int[points.length];

		for (int i = 0; i < points.length; i++) {
			xPoints[i] = (int) points[i].x;
			yPoints[i] = (int) points[i].y;
		}

		brush.setColor(new Color(90, 90, 95));
		brush.fillPolygon(xPoints, yPoints, points.length);
		brush.setColor(Color.BLACK); //black outline
		brush.drawPolygon(xPoints, yPoints, points.length);

		brush.setColor(Color.WHITE);
		brush.setFont(new Font("Arial", Font.BOLD, 11));
		brush.drawString("TRASH", (int) points[0].x + 7, (int) points[0].y + 35); //label trash
	}

	@Override
	public boolean containsPoint(Point p) {
		return this.contains(p);
	}

	//throws away the ingredient the player is carrying
	@Override
	public void onDrop(Player player) {
		player.setCarriedIngredient(null); //throws the ingredient away
		player.startPickupCooldown();//cooldown keeps the player from instantly picking up or clearing something
	}
		
	@Override
	public void onInteract() {
		//already handled
	}

	@Override
	public void update() {
		//trashcan is stationary
	}
	
}
