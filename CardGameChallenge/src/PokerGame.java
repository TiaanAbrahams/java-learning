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

    public String getWinner(){
        Player winner = null;
        Card playerCard1;
        Card playerCard2;
        int topScore;
        ArrayList<Integer> scores = new ArrayList<>();

        int highestScore = 0;

        for(Player player: players){
            playerCard1 = player.getHand().get(0);
            playerCard2 = player.getHand().get(1);

            String[] pairs = getPairs(playerCard1, playerCard2).split(",");
            int pair = Integer.valueOf(pairs[0]) + Integer.valueOf(pairs[1]);

            System.out.println("Pair = " + pair);
            scores.add(pair);
        }
        topScore = Collections.max(scores);

        if(Collections.frequency(scores, topScore)> 1){
            System.out.println("More than 2 players have the same score");

        }else{
            winner = players.get(scores.indexOf(topScore));
        }

        return winner == null? "THE GAME IS A DRAW": winner.showHand();
    }

    private String getPairs(Card card_1, Card card_2){
        int card1 = 0, card2 = 0;

        List<Integer> riverRankList = new ArrayList<>();
        for(Card card: river){
            riverRankList.add(card.rank());
        }
        card1 = Collections.frequency(riverRankList,card_1.rank());
        card2 = Collections.frequency(riverRankList,card_2.rank());

        return String.format("%d,%d", card1, card2);
    }
}
