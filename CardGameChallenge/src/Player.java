import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<Card> hand;
    private boolean result;

    public Player(String name){
        this.name = name;
        this.hand = new ArrayList<>();
    }

    public Boolean addCardToHand(Card card){
        if(hand.size() < 2){
            hand.add(card);
        }
        return hand.size() == 2;
    }

    public void showHand(){
        System.out.println("Player: " + name + " " +hand.toString());
    }
}
