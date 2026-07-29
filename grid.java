public class grid{
    private int rows;
    private int cols;
    protected char[][] defaultGrid = new char[10][10];
    
    public grid(){
            this.rows = 10;
            this.cols = 10;
            for(int i=0;i<rows;i++){
                for(int j=0;j<cols;j++){
                    defaultGrid[i][j] = '-';
                }
            }
    }
    public void printDefaultGrid(){
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(defaultGrid[i][j]);
            }
            System.out.println("");
        }
    }
    public int letterToNumber(char letter){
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
        else {
            return 10;
        }
    }
}