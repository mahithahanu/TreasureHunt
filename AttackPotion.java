package TreasureHunt;

class AttackPotion extends Potion{
    private int attackBoost;

    public AttackPotion(int itemId, String itemName, int itemQuantity, int itemPrice, String itemDescription, int healingAmount, int attackBoost) {
        super(itemId, itemName, itemQuantity, itemPrice, itemDescription, healingAmount);
        this.attackBoost = attackBoost;
    }

    @Override
    public void useItem() {
        super.useItem();
        System.out.println("Attack boost: " + attackBoost);
    }
}
