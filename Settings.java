package cs141project;

//Stores the adjustable settings for the simulation.

public class Settings {

 // Width of the grid in columns.

 public static int GRID_WIDTH = 25;

 // Height of the grid in rows.

 public static int GRID_HEIGHT = 20;

 // Number of creatures at the beginning.

 public static int STARTING_CREATURES = 50;

 // Number of food items at the beginning.

 public static int STARTING_FOOD = 25;

 // Consecutive turns without food before starvation.

 public static int STARVATION_LIMIT = 10;

 // Percentage chance of food appearing in each empty cell.

 public static int FOOD_RESPAWN_PERCENT = 2;

 // Time between turns in milliseconds.

 public static int TURN_DELAY = 400;

}