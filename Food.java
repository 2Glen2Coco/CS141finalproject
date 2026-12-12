package cs141project;

//Represents stationary food in the world.
public class Food extends Entity {

 // Creates food at a given location.
 public Food(Location location) {
     super(location);
 }

 // Food does nothing during its turn.
 public void takeTurn(World world) {
     // Food does not move.
 }

 // Returns the character used to represent food.
 public char getSymbol() {
     return 'F';
 }

 // Food cannot eat other entities.
 public boolean canEat(Entity other) {
     return false;
 }

}