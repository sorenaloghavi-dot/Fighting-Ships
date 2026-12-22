import java.util.*;
/**
 * Class which handles the players behaviors by setting up their grid.
 * @author Sorena Loghavi
 */
public class playerGrid extends grid{
    /**
     * A final array that holds the 5 ships by their lengths.
     */
    private final int[] finalShipLengthList = {2, 3, 6, 4, 5};
    /**
     * An array of the 5 ships named by their lengths.
     */
    private ArrayList<Integer> shipLengthList;
    /**
     * Object of the ship class to store the coordinates of each ship.
     */
    private ship ships = new ship();
    /**
     * Constructor which sets up the ship list and sets up the blank grid.
     */
    public playerGrid(){
        super();
        this.printDefaultGrid();
        this.shipLengthList = new ArrayList<>();
        this.shipLengthList.add(2);
        this.shipLengthList.add(3);
        this.shipLengthList.add(6);
        this.shipLengthList.add(4);
        this.shipLengthList.add(5);
    }
    /**
     * Function that sets up the players grid by inserting where the player wants his ships.
     */
    public void shipSetup(){
        int count = 1;
        Scanner scanner = new Scanner(System.in);
        char letterCoordinate = ' ';
        String direction = " ";
        int numberCoordinate = 0;
        int asciiValue = 0;
        int shipLengthSelected;
        while(count < 6){
            System.out.println("Choose the length of the ship you would like to place. (Options: 2, 3, 3, 4, 5)");
            System.out.print("Enter here:");
            try{
                shipLengthSelected = scanner.nextInt();
                
                scanner.nextLine();
                if (shipLengthSelected == 3 && !shipLengthList.contains(3)) {
                    shipLengthSelected = 6; 
                }
                if (!shipLengthList.contains(shipLengthSelected)) {
                    System.out.println("Invalid Input, ship length selected was out of range. Try again.");
                    continue;
                }
                System.out.println("Choose the letter coordinate for your ship, between A and J.");
                System.out.print("Enter here:");
                letterCoordinate = scanner.next().charAt(0);
                System.out.println("Choose the number coordinate for your ship between 1 and 10.");
                System.out.print("Enter here:");
                numberCoordinate = scanner.nextInt();
                scanner.nextLine();
                System.out.println("Choose the direction of the ship, 'up', 'down', 'left' or 'right.'");
                System.out.print("Enter here:");
                direction = scanner.nextLine().trim().toLowerCase();
                char letter = Character.toLowerCase(letterCoordinate);
                asciiValue = letter;
                if(numberCoordinate < 1 || numberCoordinate > 10 || asciiValue > 106 || asciiValue < 97){
                    System.out.println("Invalid input, number or letters out of range or already used. Try again.");
                    continue;
                }
                if(direction.toLowerCase().equals("up") == false && direction.toLowerCase().equals("down") == false && direction.toLowerCase().equals("right") == false && direction.toLowerCase().equals("left") == false){
                    System.out.println("Invalid direction, try again.");
                    continue;
                }
                if(updatePlayerGrid(letterCoordinate, numberCoordinate, direction, shipLengthSelected) == false){
                    System.out.println("Invalid input. The coordinates, ship length and direction you chose led to a coordinate being out of bounds. Try again.");
                    continue;
                }
                shipLengthList.remove(Integer.valueOf(shipLengthSelected));
                this.printDefaultGrid();
                count++;
            }
            catch (InputMismatchException e){
                System.out.println("Please input a number when asked and a letter when asked");
                scanner.nextLine();
            }
        }
    }
    /**
     * Function that updates the grid with stars based on where the player chooses to have a ship.
     * @param letter the letter coord which the player inputted.
     * @param number the number coord which the player inputted.
     * @param shipDirection the direction which the player wants the ship to face.
     * @param shipID the ID of the ship to be inserted.
     * @return whether or not the insertion was successful.
     */
    private boolean updatePlayerGrid(char letter, int number, String shipDirection, int shipID){
        int shipLength = idToLength(shipID);
        int numberFromLetter = letterToNumber(letter);
        if(shipDirection.equals("up")){
            for(int i=0; i<shipLength; i++){
                if(checkBounds(number - i, numberFromLetter) == false || alreadyUsed(number - i, numberFromLetter) == true){
                    return false;
                }
                
            }
        }
        else if(shipDirection.equals("down")){
            for(int i=0; i<shipLength; i++){
                if(checkBounds(number + i, numberFromLetter) == false || alreadyUsed(number + i, numberFromLetter) == true){
                    return false;
                }
            }
        }
        else if(shipDirection.equals("left")){
            for(int i=0; i<shipLength; i++){
                if(checkBounds(number, numberFromLetter - i) == false || alreadyUsed(number, numberFromLetter - i) == true){
                    return false;
                }
            }
        }
        else if(shipDirection.equals("right")){
            for(int i=0; i<shipLength; i++){
                if(checkBounds(number, numberFromLetter + i) == false || alreadyUsed(number, numberFromLetter + i) == true){
                    return false;
                }
            }
        }
        if(shipDirection.equals("up")){
            for(int i=0;i<shipLength;i++){
                this.defaultGrid[number - i][numberFromLetter] = "* ";
                ships.addCoordinate(shipID, number - i, numberFromLetter);
            }
        }
        else if(shipDirection.equals("down")){
            for(int i=0;i<shipLength;i++){
                this.defaultGrid[number + i][numberFromLetter] = "* ";
                ships.addCoordinate(shipID, number + i, numberFromLetter);
            }
        }
        else if(shipDirection.equals("left")){
            for(int i=0;i<shipLength;i++){
                this.defaultGrid[number][numberFromLetter - i] = "* ";
                ships.addCoordinate(shipID, number, numberFromLetter - i);
            }
        }
        else if(shipDirection.equals("right")){
            for(int i=0;i<shipLength;i++){
                this.defaultGrid[number][numberFromLetter + i] = "* ";
                ships.addCoordinate(shipID, number, numberFromLetter + i);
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
     * Function that checks if the grid spots are already used.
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
    public boolean wasHit(int row, int col){
        if(alreadyUsedHit(row, col)){
            System.out.println("This coordinate was already guessed.");
            return false;
        }
        if(this.defaultGrid[row][col].equals("* ")){
            this.defaultGrid[row][col] = "X ";
            ships.shipWasHit(ships.findKey(row, col), row, col);
            System.out.println("The enemy hit your ship at coordinates: " + numberToLetter(col) + row);
            return true;
        }
        else{
            this.defaultGrid[row][col] = "O ";
            System.out.println("The enemy missed your ship at coordinates: " + numberToLetter(col) + row);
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
                sunkShips.add(idToLength(finalShipLengthList[i]));
            }
        }
        if(sunkShips.isEmpty()){
            return "None of your ships have been sunk so far.";
        }
        return "Your ships of length(s) " + sunkShips.toString() + " were sunk!";
    }
    /**
     * Function that checks whether all the ships were sunk.
     * @return true or false.
     */
    public boolean allShipsSunk(){
        ArrayList<Integer> sunkShips = new ArrayList<>();
        for(int i=0;i<5;i++){
            if(ships.wasShipSunk(finalShipLengthList[i]) == true){
                if(finalShipLengthList[i] == 6){
                    sunkShips.add(3);
                    continue;
                }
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