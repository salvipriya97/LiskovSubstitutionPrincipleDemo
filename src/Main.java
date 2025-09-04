import com.ecom.does.not.follow.liskov.substitution.principle.DigitalProductOld;
import com.ecom.does.not.follow.liskov.substitution.principle.OrderProcessorOld;
import com.ecom.does.not.follow.liskov.substitution.principle.PhysicalProductOld;
import com.ecom.does.not.follow.liskov.substitution.principle.ProductOld;
import com.ecom.follows.liskov.substitution.principle.DigitalProduct;
import com.ecom.follows.liskov.substitution.principle.OrderProcessor;
import com.ecom.follows.liskov.substitution.principle.PhysicalProduct;
import com.ecom.follows.liskov.substitution.principle.Product;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Following Liskov Substitution Principle..");
        Product product = new PhysicalProduct("Mobile");
        Product digitalProduct = new DigitalProduct("Extended Warranty");
        OrderProcessor orderProcessor = new OrderProcessor();
        orderProcessor.processOrder(product);
        orderProcessor.processOrder(digitalProduct);

        System.out.println("Not Following Liskov Substitution Principle..");
        ProductOld productOld = new PhysicalProductOld("Mobile");
        ProductOld digitalProductOld = new DigitalProductOld("Extended Warranty");
        OrderProcessorOld orderProcessorOld = new OrderProcessorOld();
        orderProcessorOld.processOrder(productOld);
        orderProcessorOld.processOrder(digitalProductOld);
    }
}