import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.*;

public class PokerGame {
    private List<Card> river;
    private List<Player> players = new ArrayList<>();
    private Deck deck;

    public void addPlayer(String name){
        if(players.size() < 10){
            players.add(new Player(name));
        }else {
            System.out.println("The game is full");
        }

    }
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
        if(!players.isEmpty()){
            for (Player p: players){
                p.addCardToHand(deck.dealCard());
                p.addCardToHand(deck.dealCard());
                p.showHand();
            }
        }else{
            System.out.println("Please add players to the game!");
        }
    }
}
