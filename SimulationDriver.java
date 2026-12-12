package cs141project;

//Runs the simulation in the console for 20 turns.
public class SimulationDriver {

 // Creates a world and prints each simulation turn.
 public static void main(String[] args) {

     World world = new World();

     // Print the initial world.
     world.print();

     // Run 20 simulation turns.
     for (int i = 0; i < 20; i++) {

         world.takeTurn();

         world.print();
     }
 }

}