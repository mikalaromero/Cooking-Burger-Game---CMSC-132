package game;

/**@author Hansika Yan & Mikala Romero*/

public enum RecipeType {
	//added string array constructor of all the ingredients associated with each burger type
	CHEESEBURGER("cheeseburger", new String[] {"bottom bun", "patty", "cheese", "top bun"}),
	VEGGIEBURGER("veggieburger", new String[] {"bottom bun", "lettuce", "tomato", "onion", "cheese", "top bun"}),
	CHICKENSANDWICH("chickensandwich", new String[] {"bottom bun", "lettuce", "tomato", "onion", "chicken", "top bun" }),
	HAMBURGER("hamburger", new String[] {"bottom bun", "lettuce", "tomato", "onion", "patty", "top bun"});
	
	private final String name;
	private final String[] ingredients;
	
	RecipeType(String name, String[] ingredients) {
		this.name = name;
		this.ingredients = ingredients;
	}
	
	//getters:
	public String getName() {
		return name;
	}
	
	public String[] getIngredients() {
		return ingredients;
	}

}
