/**
 * A class which builds the grid to be played on by both player and computer.
 * @author Sorena Loghavi
 */
public class grid{
    /**
     * Final field which stores the number of rows in the grid.
     */
    private final int rows = 11;
    /**
     * Final field which stores the number of columns in the grid.
     */
    private final int cols = 11;
    /**
     * Field which is a 2D list to be the grid.
     */
    protected String[][] defaultGrid = new String[rows][cols];
    /**
     * Final field which stores the letters to be used to mark the columns of the grid.
     */
    private final String[] alphabet = {"  A ", "B ", "C ", "D ", "E ", "F ", "G ", "H ", "I ", "J ", ""};
    /**
     * Constructor which builds a blank grid.
     */
    public grid(){
            for(int i=0;i<rows;i++){
                for(int j=0;j<cols;j++){
                    if(i == 0){
                        defaultGrid[i][j] = alphabet[j];
                    }
                    else if(j == 0){
                        defaultGrid[i][j] = String.valueOf(i) + " ";
                    }
                    else{
                        defaultGrid[i][j] = "- ";
                    }
                }
            }
    }
    /**
     * Function that prints the grid.
     */
    public void printDefaultGrid(){
        for(int i=0;i<this.rows;i++){
            for(int j=0;j<this.cols;j++){
                System.out.print(defaultGrid[i][j]);
            }
            System.out.println("");
        }
    }
    /**
     * Function which converts a letter to the corresponding number.
     * @param letter the letter to be converted.
     * @return the number which the letter corresponds to.
     */
    public final int letterToNumber(char letter){
        letter = Character.toLowerCase(letter);
        if(letter == 'a'){
            return 1;
        }
        else if(letter == 'b'){
            return 2;
        }
        else if(letter == 'c'){
            return 3;
        }
        else if(letter == 'd'){
            return 4;
        }
        else if(letter == 'e'){
            return 5;
        }
        else if(letter == 'f'){
            return 6;
        }
        else if(letter == 'g'){
            return 7;
        }
        else if(letter == 'h'){
            return 8;
        }
        else if(letter == 'i'){
            return 9;
        }
        else if(letter == 'j') {
            return 10;
        }
        return -1;
    }
    /**
     * Function that converts a number to the corresponding letter.
     * @param num the number to be converted.
     * @return the corresponding letter.
     */
    public final char numberToLetter(int num){
        if(num == 1){
            return 'A';
        }
        else if(num == 2){
            return 'B';
        }
        else if(num == 3){
            return 'C';
        }
        else if(num == 4){
            return 'D';
        }
        else if(num == 5){
            return 'E';
        }
        else if(num == 6){
            return 'F';
        }
        else if(num == 7){
            return 'G';
        }
        else if(num == 8){
            return 'H';
        }
        else if(num == 9){
            return 'I';
        }
        else{
            return 'J';
        }
    }
}