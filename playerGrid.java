import java.util.Scanner;
public class playerGrid extends grid{
    private int[] hits;
    private int[] misses;

    public playerGrid(){
        super();
        this.printDefaultGrid();
    }
    public void shipSetup(){
        int count = 1;
        Scanner scanner = new Scanner(System.in);
        char letterCoordinate = ' ';
        String direction = "";
        int numberCoordinate = 0;
        int asciiValue = 0;
        while(count < 6){
            System.out.println("Choose the letter coordinate for your ship, between A and J.");
            System.out.println("Enter here:");
            letterCoordinate = scanner.next().charAt(0);
            System.out.println("Choose the number coordinate for your ship between 1 and 10.");
            System.out.println("Enter here:");
            numberCoordinate = scanner.nextInt();
            System.out.println("Choose the direction of the ship, 'up', 'down', 'left' or 'right.'");
            System.out.println("Enter here:");
            direction = scanner.nextLine();
            char letter = Character.toLowerCase(letterCoordinate);
            asciiValue = letter;
            if(numberCoordinate < 1 || numberCoordinate > 10 || asciiValue > 106 || asciiValue < 97){
                System.out.println("Invalid input");
                continue;
            }
            this.defaultGrid[letterToNumber(letterCoordinate)][numberCoordinate] = '*';
            count++;
        }
    }
}