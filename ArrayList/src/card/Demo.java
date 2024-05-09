package card;

import java.util.List;

public class Demo {
    public static void main(String[] args) {
        CardDemo cardDemo = new CardDemo();
        System.out.println("扑克牌: ");
       List<Card> cardList = cardDemo.ctrateCard();//生成扑克牌
        System.out.println(cardList);
//        洗牌
        System.out.println("洗牌后:");
       cardDemo.shuffleCards(cardList);
        System.out.println(cardList);
    }
}
