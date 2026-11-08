package game;

/**@author Hansika Yan & Mikala Romero*/

public class Order {
	private RecipeType recipe;
	private boolean isCompleted;
	private int timeRemaining;
	
	public Order(RecipeType recipe, int timeRemaining) {
		this.recipe = recipe;
		this.timeRemaining = timeRemaining;
		isCompleted = false;
	}
	
	//getters:
	public RecipeType getRecipe() {
		return recipe;
	}
	
	public int getTimeRemaining() {
		return timeRemaining;
	}
	
	//ticks timer down if order is still in progress or time still remains
	public void updateTimer() {
		if(timeRemaining > 0 && !isCompleted) {
			timeRemaining--;
		}
	}
	
	//checks if time has reached 0
	public boolean isExpired() {
		return timeRemaining <= 0;
	}
	
	public boolean isCompleted() {
		return isCompleted;
	}
	
	public void setCompleted(boolean completed) {
		isCompleted = completed;
	}
}
