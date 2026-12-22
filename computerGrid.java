import java.util.*;
/**
 * Class that handles the computer player which operates on random selection of where to put the ships and where to guess.
 * @author Sorena Loghavi
 */
public class computerGrid extends grid{
    /**
     * A final array that holds the 5 ships by their lengths.
     */
    private final int[] finalShipLengthList = {2, 3, 6, 4, 5};
    /**
     * An array to hold the length of the 5 ships.
     */
    private ArrayList<Integer> shipLengthList;
    /**
     * Object of the ship class to store the coordinates of each ship.
     */
    private ship ships = new ship();
    /**
     * Constructor which sets up the ship list and sets up a blank grid.
     */
    public computerGrid(){
        super();
        this.shipLengthList = new ArrayList<>();
        this.shipLengthList.add(2);
        this.shipLengthList.add(3);
        this.shipLengthList.add(6);
        this.shipLengthList.add(4);
        this.shipLengthList.add(5);
    }
    /**
     * Function that sets up the computers grid by inserting randomly where the ships will be.
     */
    public void shipSetup(){
        int count = 1;
        while(count < 6){
            Random rand = new Random();
            int row = rand.nextInt(10) + 1;
            int col = rand.nextInt(10) + 1;
            int shipLength = rand.nextInt(6-count);
            int shipDir = rand.nextInt(4);
            if(updateComputerGrid(row, col, shipDir, shipLengthList.get(shipLength)) == false){
                continue;
            }
            shipLengthList.remove(shipLengthList.get(shipLength));
            //this.printDefaultGrid();
            count++;
        }
    }
    /**
     * Function that updates the grid with stars based on where the computer randomly chooses to have a ship.
     * @param row the number coord which the computer inputted.
     * @param col the letter coord which the computer inputted.
     * @param shipDirection the direction which the computer wants the ship to face.
     * @param shipID the ID of the ship to be inserted.
     * @return whether or not the insertion was successful.
     */
    private boolean updateComputerGrid(int row, int col, int shipDirection, int shipID){
        int shipLength = idToLength(shipID);
        if(shipDirection == 0){
            for(int i=0;i<shipLength;i++){
                if(!checkBounds(row - i, col) || alreadyUsed(row - i, col)){
                    return false;
                }
            }
        }
        else if(shipDirection == 1){
            for(int i=0;i<shipLength;i++){
                if(!checkBounds(row + i, col) || alreadyUsed(row + i, col)){
                    return false;
                }
            }
        }
        else if(shipDirection == 2){
            for(int i=0;i<shipLength;i++){
                if(!checkBounds(row, col - i) || alreadyUsed(row, col - i)){
                    return false;
                }
            }
        }
        else{
            for(int i=0;i<shipLength;i++){
                if(!checkBounds(row, col + i) || alreadyUsed(row, col + i)){
                    return false;
                }
            }
        }
        if(shipDirection == 0){
            for(int i=0;i<shipLength;i++){
                this.defaultGrid[row - i][col] = "* ";
                ships.addCoordinate(shipID, row - i, col);
            }
        }
        else if(shipDirection == 1){
            for(int i=0;i<shipLength;i++){
                this.defaultGrid[row + i][col] = "* ";
                ships.addCoordinate(shipID, row + i, col);
            }
        }
        else if(shipDirection == 2){
            for(int i=0;i<shipLength;i++){
                this.defaultGrid[row][col - i] = "* ";
                ships.addCoordinate(shipID, row, col - i);
            }
        }
        else{
            for(int i=0;i<shipLength;i++){
                this.defaultGrid[row][col + i] = "* ";
                ships.addCoordinate(shipID, row, col + i);
            }
        }
        return true;
    }
    /**
     *  Function that checks if the input is outside the grids boundaries.
     *  @param y one bound to be checked.
     *  @param x one bound to be checked.
     *  @return true or false if the inputs are both inside the grids boundaries.
     */ 
    private boolean checkBounds(int y, int x){
        return y <= 10 && y > 0 && x > 0 && x <= 10;
    }
    /**
     * Function that checks if the grid spots are already used for a ship location.
     * @param y the column.
     * @param x the row.
     * @return true or false if the location is occupied by a '* '.
     */
    private boolean alreadyUsed(int x, int y){
        if(this.defaultGrid[x][y].equals("* ") || this.defaultGrid[x][y].equals("X ") || this.defaultGrid[x][y].equals("O ")){
            return true;
        }
        return false;
    }
    /**
     * Function that checks if the grid spots are already used for a guess location.
     * @param y the column.
     * @param x the row.
     * @return true or false if the location is occupied by a 'X ' or 'O '.
     */
    public boolean alreadyUsedHit(int x, int y){
        if(this.defaultGrid[x][y].equals("X ") || this.defaultGrid[x][y].equals("O ")){
            return true;
        }
        return false;
    }
    /**
     * Function that adds the other players guess to the map and see if it hits a ship.
     * @param letter the column the other player guessed.
     * @param number the row the other player guessed.
     * @return true or false if the guess hits a ship.
     */
    public boolean wasHit(char letter, int number){
        int numberFromLetter = letterToNumber(letter);
        if(alreadyUsedHit(number, numberFromLetter)){
            System.out.println("This coordinate was already guessed.");
            return false;
        }
        if(this.defaultGrid[number][numberFromLetter].equals("* ")){
            this.defaultGrid[number][numberFromLetter] = "X ";
            ships.shipWasHit(ships.findKey(number, numberFromLetter), number, numberFromLetter);
            System.out.println("You hit enemy ship at coordinates: " + letter + number);
            return true;
        }
        else{
            this.defaultGrid[number][numberFromLetter] = "O ";
            System.out.println("You missed the enemy ship at coordinates: " + letter + number);
            return false;
        }
    }
    /**
     * Function that returns a message whether or not ship(s) were sunk.
     * @return a message.
     */
    public String shipSunkMessage(){
        ArrayList<Integer> sunkShips = new ArrayList<>();
        for(int i=0;i<5;i++){
            if(ships.wasShipSunk(finalShipLengthList[i]) == true){
                if(finalShipLengthList[i] == 6){
                    sunkShips.add(3);
                    continue;
                }
                sunkShips.add(idToLength(finalShipLengthList[i]));
            }
        }
        if(sunkShips.isEmpty()){
            return "No ships have been sunk so far.";
        }
        return "The ships of length(s) " + sunkShips.toString() + " were sunk!";
    }
    /**
     * Function that checks whether all the ships were sunk.
     * @return true or false.
     */
    public boolean allShipsSunk(){
        ArrayList<Integer> sunkShips = new ArrayList<>();
        for(int i=0;i<5;i++){
            if(ships.wasShipSunk(finalShipLengthList[i]) == true){
                sunkShips.add(finalShipLengthList[i]);
            }
        }
        if(sunkShips.size() == 5){
            return true;
        }
        return false;
    }
    /**
     * Function that returns the length based on the ship id.
     * @param id the id of the ship.
     * @return the length of the ship.
     */
    public int idToLength(int id){
        if(id == 6){
            return 3;
        }
        return id;
    }
}