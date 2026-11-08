package game;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;


// Main game loop and window management for the Burger Cooking Game.
/**@author Hansika Yan & Mikala Romero*/

class CookingBurger extends Game implements KeyListener{
	private Player player;
	private List<Customer> customers;
	private List<IngredientElement> ingredientsOnCounter;
	private TrayElement tray;
	private TrashElement trash;
	private int score = 0;
	private long startTime;
	private boolean gameOver = false;
	
	private final long gameDuration = 3 * 60 * 1000; //3 minutes in milliseconds
	
	public CookingBurger() {
		super("Burger Master Chef", 800, 600);
	    //creating player, tray, & trash
	    Point[] playerShape = {
	    	new Point(0, -10),
	        new Point(15, 10),
	        new Point(-15, 10)
	    };
	    this.player = new Player(playerShape, new Point(400, 300), 0);
	    
	    Point[] trayShape = {
	        new Point(-40, -40),
	        new Point(40, -40),
	        new Point(40, 40),
	        new Point(-40, 40)
	    };
	    this.tray = new TrayElement(trayShape, new Point(300, 450), 0);
	   
	    Point[] trashShape = {
	    	new Point(0, 0),
	    	new Point(50, 0),
	    	new Point(50, 60),
	    	new Point(0, 60)
	    };
	    this.trash = new TrashElement(trashShape, new Point(700, 420), 0);
	    
	    // initializing object groups
	    this.customers = new ArrayList<>();
	    this.ingredientsOnCounter = new ArrayList<>();
	     Point[] customerShape = {
	       	new Point(-20, -20),
	       	new Point(20, -20),
	       	new Point(20, 30),
	       	new Point(-20, 30)
	    };
	     
	    // Add a customer at position (150, 150) with a CHEESEBURGER order and 30 seconds timer
	    customers.add(new Customer(customerShape, new Point(200, 250), 0, RecipeType.CHEESEBURGER, 100));
	    //Create Square Points Shape for Ingredients
	    Point[] squareShape = {
	        new Point(-15, -15),
	        new Point(15, -15),
	        new Point(15, 15),
	        new Point(-15, 15)
	    };
	    
	    //add burger ingredients to counter
	    ingredientsOnCounter.add(new IngredientElement(squareShape, new Point(50, 400), 0, "bottom bun", new Color(210, 140, 40)));
	    ingredientsOnCounter.add(new IngredientElement(squareShape, new Point(100, 400), 0, "patty", new Color(100, 50, 10)));
	    ingredientsOnCounter.add(new IngredientElement(squareShape, new Point(150, 400), 0, "cheese", Color.YELLOW));
	    ingredientsOnCounter.add(new IngredientElement(squareShape, new Point(200, 400), 0, "top bun", new Color(210, 140, 40)));
	    ingredientsOnCounter.add(new IngredientElement(squareShape, new Point(450, 400), 0, "lettuce", new Color(144,238,144)));
	    ingredientsOnCounter.add(new IngredientElement(squareShape, new Point(500, 400), 0, "tomato", Color.RED));
	    ingredientsOnCounter.add(new IngredientElement(squareShape, new Point(550, 400), 0, "onion", Color.MAGENTA));
	    ingredientsOnCounter.add(new IngredientElement(squareShape, new Point(600, 400), 0, "chicken", Color.ORANGE));
	      
	    //set input listeners
	    setFocusable(true);
	    this.requestFocus();
	    this.addKeyListener(this);
	    
	    //start clock
	    startTime = System.currentTimeMillis();
	   }
	
	@Override
	public void paint(Graphics brush) {
		//drawing kitchen wall
	    brush.setColor(new Color(40, 40, 50));
	    brush.fillRect(0, 0, getWidth(), getHeight());
	    
	    //defensive check
	    if (player == null) {
	    	return;
	    }
	    
	  //check if time is up
	    long elapsed = System.currentTimeMillis() - startTime;
	    if (elapsed >= gameDuration) {
	        gameOver = true;
	    }
	    
	  //game over screen; draws final score and stops updating the game
	    if (gameOver) {
	        brush.setColor(Color.WHITE);
	        brush.setFont(new Font("Arial", Font.BOLD, 48));
	        brush.drawString("GAME OVER", 240, 250);
	        brush.setFont(new Font("Arial", Font.BOLD, 28));
	        brush.drawString("Final Score: " + score, 280, 310);
	        return;
	    }
	    
	    //drawing kitchen table
	    brush.setColor(new Color(160, 82, 45)); // brown table top
	    brush.fillRect(0, 350, getWidth(), 250);
	 
	    //player movement & update logic
	    player.move();
	       
	    //update ingredients on counter
	    if (ingredientsOnCounter != null) {
	    	for (IngredientElement ing : ingredientsOnCounter) {
	    		ing.update();
	    		ing.paint(brush);
	    		// pick up ingredient if empty handed and colliding
	            if (player.canPickUp() && player.collides(ing)) {
	            	//create a copy so counter item stays available
	                Point[] squareShape = {
	                		new Point(-15, -15), new Point(15, -15),
	                		new Point(15, 15), new Point(-15, 15)
	                };
	                   
	                IngredientElement picked = new IngredientElement(
	                       squareShape, new Point(player.position.x, player.position.y),
	                       0, ing.getIngredientType(), ing.getColor()
	                );
	                player.setCarriedIngredient(picked);
	            }
	        }
	    }
	    
	    //update customer timers & spawn random customers
	    if (customers != null) {
	    	// remove completed or angry customers & clear the tray
	        customers.removeIf(c -> {
	        	if (c.isAngry()) {
	        		score -= 50; // score deduction when timer expires
	                if (tray != null) {
	                	tray.clearTray(); // clears the tray when an angry customer leaves
	                }
	                return true;
	        	}
	            if (c.isCompleted()) {
	            	if (tray != null) {
	            		tray.clearTray(); // clears the tray when a satisfied customer leaves
	                }
	                return true;
	            }
	            return false;
	       });
	        
	        //if no active customer exists, spawn a new one with a random recipe
	        if(customers.isEmpty()) {
	        	Point[] customerShape = {
	    			new Point(-20, -20),
	    			new Point(20, -20),
	    			new Point(20, 30),
	    			new Point(-20, 30)
	        	};

	    	//select a random recipe from the RecipeType enum
	    	RecipeType[] allRecipes = RecipeType.values();
	    	RecipeType randomRecipe = allRecipes[(int) (Math.random() * allRecipes.length)];
	    
	    	//add a new customer with 30 seconds wait time
	    	customers.add(new Customer(customerShape, new Point(150, 150), 0, randomRecipe, 100));
	        }
	    
	        //update & paint active customers
	        for (Customer c : customers) {
	        	c.update();
	        	c.paint(brush);
	        }
	    }
	    
	    //render tray & player's spatula
	    if (tray != null) {
	    	tray.paint(brush);
	    }
	    
	    player.paint(brush);
	    
	    //trash can
	    if (trash != null) {
	        trash.paint(brush);

	        if (player.collides(trash)) {
	            if (player.isCarrying()) {
	                //throw away the ingredient in hand
	            	trash.onDrop(player);
	            } else if (player.canPickUp() && tray != null) {
	                //empty-handed: dump everything on the tray
	                tray.clearTray();
	            }
	        }
	    }
	    
	    //render HUD overlay
	    brush.setColor(Color.WHITE);
	    brush.setFont(new Font("Arial", Font.BOLD, 16));
	    brush.drawString("Score: " + score, 20, 30);
	   
	    long secondsLeft = Math.max(0, (gameDuration - (System.currentTimeMillis() - startTime)) / 1000);
	    brush.drawString("Time: " + (secondsLeft / 60) + ":" + String.format("%02d", secondsLeft % 60), 680, 30);
	    
	    if (tray != null) {
	    	tray.paint(brush);
	    	
	        //put ingredient onto tray when player collides with tray
	        if (player.isCarrying() && player.collides(tray)) {
	        	tray.onDrop(player);
	        	
	            //check if recipe matches
	        	if (customers != null && !customers.isEmpty()) {
	        		Customer currentCustomer = customers.get(0);
	        		List<String> trayIngredients = tray.getIngredientNames();
	        		String[] requiredIngredients = currentCustomer.getRecipe().getIngredients();
	        		if (matchesRecipe(trayIngredients, requiredIngredients)) {
	        			score += 100;
	        			currentCustomer.setCompleted(true);
	        			tray.clearTray();
	        		}
	        	}
	        }
	   }
	}
	       
	//compare list of ingredients on tray w/ required recipe ingredients
	private boolean matchesRecipe(List<String> trayIngredients, String[] requiredIngredients) {
		if (trayIngredients.size() != requiredIngredients.length) {
			return false;
	    }
		
	    for (int i = 0; i < requiredIngredients.length; i++) {
	    	if (!trayIngredients.get(i).equalsIgnoreCase(requiredIngredients[i])) {
	    		return false;
	        }
	    }
	    return true;
	}
	
	//event when a key is pressed down; turns on the matching movement in Player
	@Override
	public void keyPressed(KeyEvent e) {
		//up arrow or W to move the player up
		if (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_W) {
			player.setForward(true);
	    }
		//down arrow or S to move the player down
	    if (e.getKeyCode() == KeyEvent.VK_DOWN || e.getKeyCode() == KeyEvent.VK_S) {
	    	player.setBackward(true);
	    }
	    //left arrow or A to move the player left
	    if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_A) {
	        player.setLeft(true);
	    }
	    //right arrow or D to move the player right
	    if (e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_D) {
	        player.setRight(true);
	    }
	}
	
	//called when a key is let go; turns off the matching movement so the player stops moving
	@Override
	public void keyReleased(KeyEvent e) {
		//up arrow or W released to stop moving up
	   if (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_W) {
	       	player.setForward(false);
	   }
	   //down arrow or S released to stop moving down
	   if (e.getKeyCode() == KeyEvent.VK_DOWN || e.getKeyCode() == KeyEvent.VK_S) {
	        player.setBackward(false);
	   }
	   //left arrow or A released to stop moving left
	   if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_A) {
	        player.setLeft(false);
	   }
	   //right arrow or D released to stop moving right
	   if (e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_D) {
	        player.setRight(false);
	   }
	}
	
	@Override
	public void keyTyped(KeyEvent e){
		//not used
	}
	
	public static void main(String[] args) {
		CookingBurger game = new CookingBurger();
		game.repaint();
	}
}