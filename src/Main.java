import com.karesova.shopping.item.Item;
import com.karesova.shopping.item.ShoppingCart;
import com.karesova.shopping.item.ShoppingCartException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;

public class Main {

    //Hlídané a nehlídané výjimky

    public static void main (String[] args){
        Item item = new Item("Sample item",new BigDecimal(10.99));
        try {
            //pokud nastavím do atributu BigDecimal -, tak k dalšímu nastavení se už nedostanu
            item.setPrice(new BigDecimal(-15.34));
        } catch(ShoppingCartException e) {
            System.err.println("Chyba při nastavování ceny: " + e.getMessage());
        }
        System.out.println("Toto se vypíše určitě!");
        System.out.println("Kategorie položky: " + item.getCategory());

        ShoppingCart cart = new ShoppingCart("Jan Novák");
        try {
            cart.addItem(new Item("chléb", new BigDecimal(27.50)));
            cart.addItem(new Item("maso", new BigDecimal(400.50)));
            cart.addItem(new Item("rohlík", new BigDecimal(2.50)));
            cart.addItem(new Item("houska", new BigDecimal(1.50)));
            cart.addItem(new Item("banán", new BigDecimal(7.50)));
            System.out.println(cart);
            cart.sortItems();
            System.out.println("Po seřazení: ");
            System.out.println(cart);
            cart.sortItems(Comparator.comparing(Item::getPrice).reversed());
            System.out.println("Po seřazení podle ceny: "+cart);
        } catch(ShoppingCartException e){
            throw new RuntimeException();
        }
    }
}