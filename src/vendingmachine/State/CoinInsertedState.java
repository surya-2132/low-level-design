package vendingmachine.State;

import vendingmachine.Entity.Inventory;
import vendingmachine.Entity.Product;
import vendingmachine.*;

public class CoinInsertedState implements State {

    VendingMachine vendingMachine;

    public CoinInsertedState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertCoin(double amount) {
        vendingMachine.setAmount(vendingMachine.getAmount() + amount);
    }

    @Override
    public void pressButton(int aisleNumber) {

        Inventory inventory = vendingMachine.getInventory();
        Product product = inventory.getProductAt(aisleNumber);

        if (!vendingMachine.hasSufficientAmount(product.getPrice()))
            throw new IllegalStateException("Insufficient amount");

        if (!inventory.checkIfProductAvailable(product.getId()))
            throw new IllegalStateException("Product not available");

        vendingMachine.setCurVendingMachineState(vendingMachine.getDispenseState());
    }

    @Override
    public void dispense(int aisleNumber) {
        throw new IllegalStateException("Product not chosen yet");
    }
}

