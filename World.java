package cs141project;

import java.util.ArrayList;

//Stores the grid and manages the simulation.
public class World {

 private Entity[][] grid;
 private int height;
 private int width;
 private int turn;

 // Creates the world and its starting population.
 public World() {

     height = Settings.GRID_HEIGHT;
     width = Settings.GRID_WIDTH;
     turn = 0;

     grid = new Entity[height][width];

     populate();
 }

 // Returns the height of the grid.
 public int getHeight() {
     return height;
 }

 // Returns the width of the grid.
 public int getWidth() {
     return width;
 }

 // Returns the current turn number.
 public int getTurn() {
     return turn;
 }

 // Checks whether a position is inside the grid.
 public boolean isInside(int row, int col) {

     return row >= 0 && row < height
             && col >= 0 && col < width;
 }

 // Returns the entity at a given position.
 public Entity getEntity(int row, int col) {

     if (!isInside(row, col)) {
         return null;
     }

     return grid[row][col];
 }

 // Adds an entity if its location is empty.
 public boolean addEntity(Entity entity) {

     if (entity == null) {
         return false;
     }

     int row = entity.getLocation().getRow();
     int col = entity.getLocation().getCol();

     if (!isInside(row, col)) {
         return false;
     }

     if (grid[row][col] != null) {
         return false;
     }

     grid[row][col] = entity;

     return true;
 }

 // Removes an entity from its current cell.
 public void removeEntity(Entity entity) {

     if (entity == null) {
         return;
     }

     int row = entity.getLocation().getRow();
     int col = entity.getLocation().getCol();

     if (!isInside(row, col)) {
         return;
     }

     if (grid[row][col] == entity) {
         grid[row][col] = null;
     }
 }

 // Finds a randomly selected empty cell.
 public Location randomEmptyLocation() {

     ArrayList<Location> emptyCells =
             new ArrayList<Location>();

     for (int row = 0; row < height; row++) {

         for (int col = 0; col < width; col++) {

             if (grid[row][col] == null) {

                 Location location =
                         new Location(row, col);

                 emptyCells.add(location);
             }
         }
     }

     if (emptyCells.size() == 0) {
         return null;
     }

     int index = RandomFactory.randomInt(emptyCells.size());

     return emptyCells.get(index);
 }

 // Adds the initial creatures and food to the world.
 public void populate() {

     for (int i = 0; i < Settings.STARTING_CREATURES; i++) {

         Location location = randomEmptyLocation();

         if (location == null) {
             break;
         }

         Creature creature = new Creature(location);

         addEntity(creature);
     }

     for (int i = 0; i < Settings.STARTING_FOOD; i++) {

         Location location = randomEmptyLocation();

         if (location == null) {
             break;
         }

         Food food = new Food(location);

         addEntity(food);
     }
 }

 // Finds the nearest entity with the requested symbol.
 public Location findNearest(Location start, char symbol) {

     Location nearest = null;
     int shortestDistance = height + width;

     for (int row = 0; row < height; row++) {

         for (int col = 0; col < width; col++) {

             Entity entity = grid[row][col];

             if (entity != null) {

                 if (entity.getSymbol() == symbol) {

                     Location location = entity.getLocation();

                     int distance = start.distanceTo(location);

                     if (distance < shortestDistance) {

                         shortestDistance = distance;
                         nearest = location;
                     }
                 }
             }
         }
     }

     return nearest;
 }

 // Finds the nearest food to a given location.
 public Location findNearestFood(Location start) {

     return findNearest(start, 'F');
 }

 // Moves an entity into an empty or edible neighboring cell.
 public boolean moveEntity(Entity entity, int row, int col) {

     if (entity == null) {
         return false;
     }

     if (!isInside(row, col)) {
         return false;
     }

     Location oldLocation = entity.getLocation();

     int oldRow = oldLocation.getRow();
     int oldCol = oldLocation.getCol();

     if (getEntity(oldRow, oldCol) != entity) {
         return false;
     }

     Location newLocation = new Location(row, col);

     // Prevent diagonal moves and moves of multiple cells.
     if (oldLocation.distanceTo(newLocation) != 1) {
         return false;
     }

     Entity destination = grid[row][col];

     // An occupied cell can only be entered if it is edible.
     if (destination != null) {

         if (!entity.canEat(destination)) {
             return false;
         }

         removeEntity(destination);
     }

     grid[oldRow][oldCol] = null;

     grid[row][col] = entity;

     entity.setLocation(newLocation);

     return true;
 }

 // Collects the entities currently in the world.
 public ArrayList<Entity> getEntities() {

     ArrayList<Entity> entities =
             new ArrayList<Entity>();

     for (int row = 0; row < height; row++) {

         for (int col = 0; col < width; col++) {

             if (grid[row][col] != null) {

                 entities.add(grid[row][col]);
             }
         }
     }

     return entities;
 }

 // Gives each existing entity one turn.
 public void takeTurn() {

     turn++;

     ArrayList<Entity> entities = getEntities();

     for (int i = 0; i < entities.size(); i++) {

         Entity entity = entities.get(i);

         int row = entity.getLocation().getRow();
         int col = entity.getLocation().getCol();

         // Only act if the entity is still in the world.
         if (getEntity(row, col) == entity) {

             entity.takeTurn(this);
         }
     }

     respawnFood();
 }

 // Gives each empty cell a chance to produce food.
 public void respawnFood() {

     for (int row = 0; row < height; row++) {

         for (int col = 0; col < width; col++) {

             if (grid[row][col] == null) {

                 if (RandomFactory.chance(
                         Settings.FOOD_RESPAWN_PERCENT)) {

                     Location location =
                             new Location(row, col);

                     Food food = new Food(location);

                     addEntity(food);
                 }
             }
         }
     }
 }

 // Prints the current world to the console.
 public void print() {

     System.out.println("Turn: " + turn);

     for (int row = 0; row < height; row++) {

         for (int col = 0; col < width; col++) {

             Entity entity = grid[row][col];

             if (entity == null) {

                 System.out.print(". ");

             } else {

                 System.out.print(entity.getSymbol() + " ");
             }
         }

         System.out.println();
     }

     System.out.println();
 }

}