import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.*;

public class PokerGame {
    private List<Card> river;
    private Player player = new Player("Tiaan");
    private Deck deck;


    public PokerGame() {
        this.river = new ArrayList<>();
        this.deck = new Deck();
    }

    public List<Card> dealRiver() {
        for (int i = 0; i < 8; i++) {
            if (i == 0 || i == 3 || i == 5) {//Burnt Cards
                deck.dealCard();

            } else {
                river.add(deck.dealCard());
            }
        }
        System.out.println("River: " + river.toString());
        return river;
    }

    public void dealCards(){
        player.addCardToHand(deck.dealCard());
        player.addCardToHand(deck.dealCard());
        player.showHand();
    }
}
