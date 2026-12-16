package TreasureHunt;

class Potion extends Item{
    private int healingAmount;

    public Potion(int itemId, String itemName, int itemQuantity, int itemPrice, String itemDescription, int healingAmount) {
        super(itemId, itemName, itemQuantity, itemPrice, itemDescription);
        this.healingAmount = healingAmount;
    }

    @Override
    public void useItem() {
        System.out.println("Using potion to heal: " + healingAmount);
    }
}
