import java.util.*;
/**
 * Runs the Fighting Ships game.
 * @author Sorena Loghavi.
 */
public class main{
    /**
     * Sets up the boards and runs the game.
     * @param args command line arguments (not used).
     */
    public static void main(String[]args){
        grid blankGrid = new grid();
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Fighting Ships!");
        System.out.println("This game is a strategy game where you choose where you want to place your 5 ships of different lengths,");
        System.out.println("and try to guess where the opponent has placed all his ships to see who sinks all the ships first.");
        System.out.print("Type your username to continue:");
        String name = input.nextLine();
        System.out.println();
        playerGrid playerOne = new playerGrid();
        playerGuessGrid guesses = new playerGuessGrid();
        playerOne.shipSetup();
        computerGrid computer = new computerGrid();
        computer.shipSetup();
        char col;
        int row;
        int compRow;
        int compCol;
        while(playerOne.allShipsSunk() == false && computer.allShipsSunk() == false){
            Random rand = new Random();
            //Player guessing logic.
            try{
                System.out.print("Enter a letter for the column you want to guess: ");
                col = input.next().charAt(0);
                input.nextLine();
                col = Character.toLowerCase(col);
                System.out.print("Enter a number for the row you want to guess: ");
                row = input.nextInt();
                if(row < 1 || row > 10 || blankGrid.letterToNumber(col) == -1){
                    System.out.println("Invalid input, outside of grid bounds.");
                    continue;
                }
            
                System.out.println();
                if (computer.alreadyUsedHit(row, blankGrid.letterToNumber(col))) {
                    System.out.println("Already guessed, try again.");
                    continue;
                }
                if(computer.wasHit(col, row)){
                    guesses.addHit(col, row);
                }
                else{
                    guesses.addMiss(col, row);
                }
                guesses.printDefaultGrid();
                System.out.println(computer.shipSunkMessage());
            }
            catch (InputMismatchException e){
                System.out.println("Invalid input.");
                input.nextLine();
                continue;
            }
            if(computer.allShipsSunk()){
                break;
            }
            //Computer guessing logic.
            do {
                compRow = rand.nextInt(10) + 1;
                compCol = rand.nextInt(10) + 1;
            } while (playerOne.alreadyUsedHit(compRow, compCol));
            playerOne.wasHit(compRow, compCol);
            playerOne.printDefaultGrid();
            System.out.println(playerOne.shipSunkMessage());
        }
        if(computer.allShipsSunk()){
            System.out.println("You win! Amazing, you sank all the enemy ships!");
        }
        else{
            System.out.println("You lost. The enemy sank all your ships.");
        }
    }
}