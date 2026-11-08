package game;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

//class represents the tray element where ingredients are dropped to construct a burger

/**@author Hansika Yan & Mikala Romero*/

public class TrayElement extends Polygon implements Element, Droppable{
	//static inner class defining position for ingredient placement:
	public static class AssemblyBin {
		private final int minX, maxX, minY, maxY;
	    
		public AssemblyBin(int centerX, int centerY, int width, int height) {
			this.minX = centerX - width / 2;
	        this.maxX = centerX + width / 2;
	        this.minY = centerY - height / 2;
	        this.maxY = centerY + height / 2;
		}
		
		public boolean contains(Point p) {
			return p.x >= minX && p.x <= maxX && p.y >= minY && p.y <= maxY;
	    }
	}
	
	private final AssemblyBin bin;
	private final List<IngredientElement> stackedIngredients = new ArrayList<>();

	public TrayElement(Point[] shape, Point position, double rotation) {
		super(shape, position, rotation);
	    this.bin = new AssemblyBin((int) position.x, (int) position.y, 100, 100);
	}
	
	public void addIngredient(IngredientElement ing) {
	    int offset = stackedIngredients.size() * 10;
	    ing.position.x = this.position.x + 20;
	    ing.position.y = this.position.y + 20 - offset; //stacks ingredients vertically
	       stackedIngredients.add(ing);
	}
	   
	//returns names of all ingredients stacked on the tray
	public List<String> getIngredientNames() {
	       List<String> names = new ArrayList<>();
	       for (IngredientElement ing : stackedIngredients) {
	           names.add(ing.getIngredientType());
	       }
	       return names;
	}
	
	//clears the tray when a burger is successfully given to customer or discarded
	public void clearTray() {
		stackedIngredients.clear();
	}
	
	@Override
	public boolean containsPoint(Point p) {
	    return bin.contains(p);
	}
	  
	@Override
	public void onInteract() {
	//handle tray interaction logic
	}
	
	@Override
	public void paint(Graphics brush) {
		Point[] points = getPoints();
		int[] xPoints = new int[points.length];
		int[] yPoints = new int[points.length];
		
		for(int i = 0; i < points.length; i++) {
			xPoints[i] = (int) points[i].x;
			yPoints[i] = (int) points[i].y;
		}
	    
		brush.setColor(Color.GRAY);
	    brush.fillPolygon(xPoints, yPoints, points.length);
	    
	    //draws each stacked ingredient on top of tray
	    for(IngredientElement ing : stackedIngredients) {
	    	ing.paint(brush);
	    }
	}
	   
	@Override
	public void onDrop(Player player) {
		addIngredient(player.getCarriedIngredient());
		player.setCarriedIngredient(null);
		player.startPickupCooldown();
	}
	
	@Override
	public void update() {
		//tray is stationary
	}
}
