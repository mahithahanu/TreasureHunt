
package TreasureHunt;

import java.util.ArrayList;
import java.util.List;

public class Shop {

    private List<Item> availableItems = new ArrayList<>();

    public Shop() {
        addItemsToShop();
    }

    public void addItemsToShop() {

        availableItems.add(new Weapon(1, "Wooden Sword", 1, 20, "Basic sword", 5));
        availableItems.add(new Weapon(2, "Iron Sword", 1, 40, "Iron sword", 10));
        availableItems.add(new Weapon(3, "Steel Sword", 1, 100, "Strong steel sword", 20));
        availableItems.add(new Weapon(4, "Dragon Sword", 1, 150, "Powerful dragon sword", 30));

        availableItems.add(new Potion(5, "Small Healing Potion", 1, 15, "Restores 20 health", 20));
        availableItems.add(new Potion(6, "Medium Healing Potion", 1, 30, "Restores 40 health", 40));
        availableItems.add(new Potion(7, "Large Healing Potion", 1, 50, "Restores 70 health", 70));
        availableItems.add(new AttackPotion(8, "Attack Boost Potion", 1, 40,"Temporarily increases attack damage", 0, 10));
    }

    public void displayShopItems() {
        System.out.println("========== SHOP ==========");

        for (Item item : availableItems) {
            item.getItemDetails();
            System.out.println("-------------------------");
        }
    }

    public boolean checkAffordability(Player player, Item item) {
        return player.getCoins() >= item.getItemPrice();
    }

    public void purchaseItem(Player player, int itemId) {

        Item selectedItem = null;

        for (Item item : availableItems) {
            if (item.getItemId() == itemId) {
                selectedItem = item;
                break;
            }
        }

        if (selectedItem == null) {
            System.out.println("Invalid item ID!");
            return;
        }

        if (!player.getInventory().isAvailableSpace()) {
            System.out.println("Your inventory is full!");
            return;
        }

        if (!checkAffordability(player, selectedItem)) {
            System.out.println("Insufficient coins!");
            return;
        }

        player.reduceCoins(selectedItem.getItemPrice());

        player.getInventory().addItem(selectedItem);

        displayPurchaseMessage(selectedItem);

        availableItems.remove(selectedItem);
    }

    public void displayPurchaseMessage(Item item) {
        System.out.println("\nPurchase successful!");
        System.out.println("You purchased: " + item.getItemName());
        System.out.println("Price: " + item.getItemPrice() + " coins");
    }
}
