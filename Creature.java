package cs141project;

//Represents a creature that searches for food.
public class Creature extends Entity {

 private int hunger;

 // Creates a creature with no initial hunger.
 public Creature(Location location) {
     super(location);
     hunger = 0;
 }

 // Returns the creature's current hunger.
 public int getHunger() {
     return hunger;
 }

 // Returns the character used to represent a creature.
 public char getSymbol() {
     return 'C';
 }

 // Determines whether the creature can eat an entity.
 public boolean canEat(Entity other) {

     if (other == null) {
         return false;
     }

     return other.getSymbol() == 'F';
 }

 // Searches for food, moves and updates hunger.
 public void takeTurn(World world) {

     hunger++;

     Location food = world.findNearestFood(getLocation());

     if (food != null) {
         moveToward(world, food);
     }

     if (hunger >= Settings.STARVATION_LIMIT) {
         world.removeEntity(this);
     }
 }

 // Attempts to move one cell closer to a target.
 public void moveToward(World world, Location target) {

     int row = getLocation().getRow();
     int col = getLocation().getCol();

     int targetRow = target.getRow();
     int targetCol = target.getCol();

     // Try moving vertically first.
     if (targetRow < row) {

         if (tryMove(world, row - 1, col)) {
             return;
         }

     } else if (targetRow > row) {

         if (tryMove(world, row + 1, col)) {
             return;
         }
     }

     // Try moving horizontally if necessary.
     if (targetCol < col) {

         tryMove(world, row, col - 1);

     } else if (targetCol > col) {

         tryMove(world, row, col + 1);
     }
 }

 // Attempts a move and resets hunger if food is eaten.
 public boolean tryMove(World world, int row, int col) {

     if (!world.isInside(row, col)) {
         return false;
     }

     Entity destination = world.getEntity(row, col);

     boolean eating = canEat(destination);

     boolean moved = world.moveEntity(this, row, col);

     if (!moved) {
         return false;
     }

     if (eating) {
         hunger = 0;
     }

     return true;
 }

}