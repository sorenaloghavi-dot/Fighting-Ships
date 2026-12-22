/**
 * Class to handle the coordinates.
 * @author Sorena Loghavi
 */
public class coordinate{
    /**
     * Private field to hold the row.
     */
    private int row;
    /**
     * Private field to hold the column.
     */
    private int col;
    /**
     * Constructor to set up the coordinate based on input.
     * @param row the row of the coordinate.
     * @param col the column of the coordinate.
     */
    public coordinate(int row, int col){
        this.row = row;
        this.col = col;
    }
    /**
     * Returns the row.
     * @return the row.
     */
    public int getRow(){
        return row;
    }
    /**
     * Returns the column.
     * @return the column.
     */
    public int getCol(){
        return col;
    }
    /**
     * Checks whether this coordinate is equal to another object.
     * @param o the object to compare with.
     * @return true or false if they are the same.
     */
    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(!(o instanceof coordinate)){
            return false;
        }
        coordinate other = (coordinate) o;
        return this.getCol() == other.getCol() && this.getRow() == other.getRow();
    }
    /**
     * Returns a hash code based on this coordinate's row and column.
     * @return the hashCode for this coordinate.
     */
    @Override
    public int hashCode(){
        return java.util.Objects.hash(getRow(), getCol());
    }
}
