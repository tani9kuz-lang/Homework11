//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(123456, "iPhone 17", 73000, "'Phone'");
        Product product2 = new Product(938472, "MSI Prestige 15", 123000, "'Laptop'");
        Product product3 = new Product(345678, "Samsung galaxy 20", 54000, "'Phone'");
        Product product4 = new Product(132526, "Case iPhone 17", 1200, "'Accessories'");
        Product product5 = new Product(132526, "Case iPhone 17", 1200, "'Accessories'");

        System.out.println(product1);

        System.out.println(product1.equals(product2));
        System.out.println(product3.equals(product4));
        System.out.println(product4.equals(product5));

        //Order
        Product[] productBasket1 = {product1, product4};
        Product[] productBasket2 = {product4, product1};
        Product[] productBasket3 = {product5, product3};

        Order order1 = new Order("Ivanov Ivan", productBasket1);
        Order order2 = new Order("Ivanov Ivan", productBasket2);
        Order order3 = new Order("Max Petrov", productBasket3);

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);

        System.out.println("order1 = order2 = " + order1.equals(order2));
        System.out.println("order1 = order3 = " + order1.equals(order3));

    }


}