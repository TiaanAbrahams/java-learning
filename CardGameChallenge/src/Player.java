import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<Card> hand;

    public Player(String name){
        this.name = name;
        this.hand = new ArrayList<>();
    }

    public void addCardToHand(Card card){
        if(hand.size() < 2){
            hand.add(card);
        }
    }

    public void showHand(){
        System.out.println("Player: " + name + " " +hand.toString());
    }
}
