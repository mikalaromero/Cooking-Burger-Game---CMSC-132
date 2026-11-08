package game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

/**@author Hansika Yan & Mikala Romero*/

public class Customer extends  Polygon implements Element {
	private final RecipeType recipe;
	   private final OrderTimer timer;
	   private boolean isAngry;
	   private boolean isCompleted;
	   
	   //inner class that manages the time of the order & determines if customer is angry.
	   public class OrderTimer {
	       private int remainingTicks;
	       private final int maxTicks;
	       
	       public OrderTimer(int maxSeconds) {
	           this.maxTicks = maxSeconds * 10; //10 ticks per second (0.1s repaint interval)
	           this.remainingTicks = maxTicks;
	       }
	       
	       public void update() {
	           if (remainingTicks > 0) {
	               remainingTicks--;
	           } else {
	               isAngry = true;
	           }
	       }
	       
	       public double getTimeRatio() {
	           return (double) remainingTicks / maxTicks;
	       }
	       
	       public boolean isExpired() {
	           return remainingTicks <= 0;
	       }
	   }
	   
	   
	   public Customer(Point[] shape, Point position, double rotation, RecipeType recipe, int maxSeconds) {
	       super(shape, position, rotation);
	       this.recipe = recipe;
	       this.timer = new OrderTimer(maxSeconds);
	       this.isAngry = false;
	       this.isCompleted = false;
	   }
	   
	   @Override
	   public void update() {
	       if (!isAngry && !isCompleted) {
	           timer.update();
	       }
	   }
	   
	   public RecipeType getRecipe() {
	       return recipe;
	   }
	   
	   public boolean isAngry() {
	       return isAngry;
	   }
	   
	   public boolean isCompleted() {
	       return isCompleted;
	   }
	   
	   public void setCompleted(boolean isCompleted) {
	       this.isCompleted = isCompleted;
	   }
	   
	   public OrderTimer getTimer() {
	       return timer;
	   }
	   
	   @Override
	   public void paint(Graphics brush) {
		   
	       //get shape vertices
	       Point[] points = getPoints();
	       int[] xPoints = new int[points.length];
	       int[] yPoints = new int[points.length];
	       
	       for (int i = 0; i < points.length; i++) {
	           xPoints[i] = (int) points[i].x;
	           yPoints[i] = (int) points[i].y;
	       }
	       
	       int centerX = (int) position.x;
	       int centerY = (int) position.y;
	       
	       //drawing customer body (rectangle)
	       brush.setColor(new Color(70, 130, 180)); //blue shirt
	       brush.fillPolygon(xPoints, yPoints, points.length);
	       brush.setColor(Color.BLACK);
	       brush.drawPolygon(xPoints, yPoints, points.length);
	       //drawing customer head (circle)
	       int headRadius = 20;
	       int headX = centerX - headRadius + 20;
	       int headY = centerY - 30;
	       brush.setColor(new Color(255, 220, 177)); //peach skin tone
	       brush.fillOval(headX, headY, headRadius * 2, headRadius * 2);
	       brush.setColor(Color.BLACK);
	       brush.drawOval(headX, headY, headRadius * 2, headRadius * 2);
	       //drawing recipe speech bubble (box next to customer)
	       if (!isAngry && recipe != null) {
	           String[] ingredients = recipe.getIngredients();
	           int boxX = centerX + 45;
	           int boxY = centerY - 50;
	           int boxWidth = 140;
	           int boxHeight = 25 + (ingredients.length * 18);
	           //white speech bubble
	           brush.setColor(Color.WHITE);
	           brush.fillRect(boxX, boxY, boxWidth, boxHeight);
	           brush.setColor(Color.BLACK);
	           brush.drawRect(boxX, boxY, boxWidth, boxHeight);
	           //recipe title
	           brush.setFont(new Font("Arial", Font.BOLD, 12));
	           brush.drawString(recipe.getName().toUpperCase(), boxX + 8, boxY + 18);
	           //ingredient list
	           brush.setFont(new Font("Arial", Font.PLAIN, 11));
	           for (int i = 0; i < ingredients.length; i++) {
	               brush.drawString("- " + ingredients[i], boxX + 10, boxY + 36 + (i * 18));
	           }
	           //patience bar using getTimeRatio()
	           double ratio = timer.getTimeRatio();
	           brush.setColor(Color.RED);
	           brush.fillRect(boxX + 10, boxY - 10, boxWidth - 20, 5);
	           brush.setColor(Color.GREEN);
	           brush.fillRect(boxX + 10, boxY - 10, (int) ((boxWidth - 20) * ratio), 5);
	       }
	   }
	   
	   @Override
	   public void onInteract() {
	       //logic when player touches customer
	   }
	   
	   @Override
	   public boolean containsPoint(Point p) {
	       return this.contains(p);
	   }

	
}
