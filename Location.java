package cs141project;

//Represents a position in the grid.

public class Location {

 private int row;

 private int col;

 // Creates a location using a row and column.

 public Location(int row, int col) {

     this.row = row;

     this.col = col;

 }

 // Returns the row.

 public int getRow() {

     return row;

 }

 // Returns the column.

 public int getCol() {

     return col;

 }

 // Changes the row.

 public void setRow(int row) {

     this.row = row;

 }

 // Changes the column.

 public void setCol(int col) {

     this.col = col;

 }

 // Calculates the distance to another location.

 public int distanceTo(Location other) {

     int rowDistance = row - other.getRow();

     int colDistance = col - other.getCol();

     if (rowDistance < 0) {

         rowDistance = -rowDistance;

     }

     if (colDistance < 0) {

         colDistance = -colDistance;

     }

     return rowDistance + colDistance;

 }

}