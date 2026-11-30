import java.sql.SQLOutput;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean whileLoopValue = true;

        while (whileLoopValue){
            System.out.println("Please enter Start to Start a game or Exit to Exit the game");
            String value = scanner.next();
            value = value.toUpperCase();

            switch (value){
                case "EXIT" -> {
                    whileLoopValue = false;
                    System.out.println("Exiting the game!");
                    break;
                }
                case "START" ->{
                    PokerGame newGame = new PokerGame();
                    newGame.dealCards();
                    newGame.dealRiver();
                    break;
                }
            }
        }
    }
}