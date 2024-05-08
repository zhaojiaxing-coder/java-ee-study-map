package card;

import java.util.ArrayList;
import java.util.List;

public class CardDemo {
    private final String[] suits = {"♥","♠","♦","♣"};
    public List<Card> ctrateCard(){
        List<Card> cardList = new ArrayList<>();
        for (int i = 0; i <4 ; i++) {
            for (int j = 1; j < 13; j++) {
                Card card = new Card(suits[i],j);
                cardList.add(card);
            }
        }
        return cardList;
    }
}
