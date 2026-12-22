/**
 * Class that handles the guess grid for the player.
 * @author Sorena Loghavi.
 */
public class playerGuessGrid extends grid {
    /**
     * Constructor to create an empty grid.
     */
    public playerGuessGrid(){
        super();
    }
    /**
     * Adds a "X " to the coordinate.
     * @param row the row of the grid.
     * @param letter the column of the grid.
     */
    public void addHit(char letter, int row){
        int col = this.letterToNumber(letter);
        this.defaultGrid[row][col] = "X ";
    }
    /**
     * Adds a "O " to the coordinate.
     * @param row the row of the grid.
     * @param letter the column of the grid.
     */
    public void addMiss(char letter, int row){
        int col = this.letterToNumber(letter);
        this.defaultGrid[row][col] = "O ";
    }
}
