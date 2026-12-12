package cs141project;

import java.util.Random;

//Generates random locations and percentage chances.
public class RandomFactory {

 private static Random random = new Random();

 // Creates a random location inside the given dimensions.
 public static Location randomLocation(int height, int width) {

     int row = random.nextInt(height);
     int col = random.nextInt(width);

     return new Location(row, col);
 }

 // Returns a random integer from zero to max minus one.
 public static int randomInt(int max) {

     return random.nextInt(max);
 }

 // Returns true according to a whole-number percentage.
 public static boolean chance(int percent) {

     int number = random.nextInt(100);

     return number < percent;
 }

}