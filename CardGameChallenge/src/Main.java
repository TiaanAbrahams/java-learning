import java.sql.SQLOutput;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean whileLoopValue = true;

        while (whileLoopValue){
            System.out.println("Please enter Start or Exit");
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
                    System.out.println("Enter player names");
                    String name = null;
                    int count = 1;
                    scanner.nextLine();
                    while (true){
                        System.out.println("Enter player no " + count++);
                        name = scanner.nextLine();

                        if(name.equalsIgnoreCase("q")){
                            break;
                        }
                        newGame.addPlayer(name);
                    }
                    newGame.dealCards();
                    newGame.dealRiver();
                    System.out.println(newGame.getWinner());
                    break;
                }
            }
        }
    }
}