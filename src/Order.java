import java.util.Arrays;

public class Order {
    String customer;
    Product[] basket;

    public Order ( String customer, Product basket){
        this.customer = customer;
        this.basket = new Product[3];
    }

    @Override
    public String toString() {
        return "Customer: " + this.customer + Arrays.toString(basket);
    }
}
