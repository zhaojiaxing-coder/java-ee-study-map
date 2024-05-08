package card;

import java.util.List;

public class Demo {
    public static void main(String[] args) {
        CardDemo cardDemo = new CardDemo();
        System.out.println("扑克牌: ");
       List<Card> cardList = cardDemo.ctrateCard();
        System.out.println(cardList);
    }
}
