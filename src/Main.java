//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(123456, "iPhone 17", 73000, "'Phone'");
        Product product2 = new Product(938472, "MSI Prestige 15", 123000, "'Laptope'");
        Product product3 = new Product(345678, "Samsung galaxy 20", 54000, "'Phone'");
        Product product4 = new Product(132526, "Case iPhone 17", 1200, "'Accessories'");
        System.out.println(product1);
        System.out.println(product2);
        System.out.println(product3);
        System.out.println(product4);

        System.out.println(product1.equals(product2));
        System.out.println(product3.equals(product4));

        //Order


        Order customer1 = new Order("Ivanov Ivan", );

    }


}