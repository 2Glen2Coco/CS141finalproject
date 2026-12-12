package cs141project;

//Abstract parent class for all agents in the world.

public abstract class Entity {

 private Location location;

 // Creates an entity at a given location.

 public Entity(Location location) {

     this.location = location;

 }

 // Returns the entity's current location.

 public Location getLocation() {

     return location;

 }

 // Updates the entity's location.

 public void setLocation(Location location) {

     this.location = location;

 }

 // Checks whether the entity is at a given position.

 public boolean isAt(int row, int col) {

     return location.getRow() == row

             && location.getCol() == col;

 }

 // Determines what the entity does during a turn.

 public abstract void takeTurn(World world);

 // Returns the character representing the entity.

 public abstract char getSymbol();

 // Determines whether this entity can eat another entity.

 public abstract boolean canEat(Entity other);

}