package TreasureHunt;

public class Weapon extends Item {
    private int damage;

    public Weapon(int itemId, String itemName, int itemQuantity, int itemPrice, String itemDescription, int damage) {
        super(itemId, itemName, itemQuantity, itemPrice, itemDescription);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public void useItem() {
        System.out.println("Using weapon with damage: " + damage);
    }

}
