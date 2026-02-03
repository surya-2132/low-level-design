package vendingmachine;

import vendingmachine.Entity.Inventory;
import vendingmachine.Entity.Product;
import vendingmachine.State.CoinInsertedState;
import vendingmachine.State.DispenseState;
import vendingmachine.State.NoCoinInsertedState;
import vendingmachine.State.State;

public class VendingMachine {

    private final NoCoinInsertedState noCoinInsertedState;
    private final CoinInsertedState coinInsertedState;
    private final DispenseState dispenseState;
    private State curVendingMachineState;

    private final Inventory inventory;
    private double amount;

    private static final int AISLE_COUNT = 2;

    public VendingMachine() {
        noCoinInsertedState = new NoCoinInsertedState(this);
        coinInsertedState = new CoinInsertedState(this);
        dispenseState = new DispenseState(this);

        curVendingMachineState = noCoinInsertedState;
        inventory = new Inventory(AISLE_COUNT);
        amount = 0.0;
    }

    public boolean hasSufficientAmount(double expected) {
        return expected <= this.amount;
    }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Inventory getInventory() { return inventory; }

    public NoCoinInsertedState getNoCoinInsertedState() { return noCoinInsertedState; }
    public CoinInsertedState getCoinInsertedState() { return coinInsertedState; }
    public DispenseState getDispenseState() { return dispenseState; }

    public void setCurVendingMachineState(State state) {
        this.curVendingMachineState = state;
    }

    public void insertCoin(double amt) {
        curVendingMachineState.insertCoin(amt);
    }

    public void pressButton(int aisle) {
        curVendingMachineState.pressButton(aisle);
        curVendingMachineState.dispense(aisle);
    }

    public void addProduct(Product product) {
        try {
            inventory.addProduct(product);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
