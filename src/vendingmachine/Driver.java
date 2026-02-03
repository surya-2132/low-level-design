package vendingmachine;

import vendingmachine.Entity.Product;

public class Driver {
    public static void main(String[] args) {

        VendingMachine vendingMachine = new VendingMachine();

        // Add products
        vendingMachine.addProduct(new Product(1, 10.0));  // Product with id=1, price=10
        vendingMachine.addProduct(new Product(1, 10.0));  // Same product id → increments count
        vendingMachine.addProduct(new Product(2, 15.0));  // Another product

        System.out.println("=== Buying Product from Aisle 1 ===");

        vendingMachine.insertCoin(5);   // insufficient
        vendingMachine.insertCoin(10);  // total = 15

        // Choose aisle 1 (contains product with id=1)
        vendingMachine.pressButton(1);

        System.out.println("=== Buying Product from Aisle 2 ===");

        vendingMachine.insertCoin(20); // insert enough money
        vendingMachine.pressButton(2);

        System.out.println("=== Program Complete ===");
    }
}
