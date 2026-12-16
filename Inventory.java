package TreasureHunt;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private int maxInventory;
    private List<Item> items = new ArrayList<>();

    public Inventory(int maxInventory) {
        this.maxInventory = maxInventory;
    }

    public boolean isAvailableSpace() {
        return items.size() < maxInventory;
    }

    public int getAvailableSpace() {
        return maxInventory - items.size();
    }

    public boolean containsItem(Item item) {
        return items.contains(item);
    }

    public void addItem(Item item) {
        if (isAvailableSpace()) {
            items.add(item);
        } else {
            System.out.println("Inventory is full. Cannot add more items.");
        }
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public void useItem(Item item) {
        if (items.contains(item)) {
            item.useItem();
            if (item instanceof Potion) {
                item.decreaseQuantity(1);
                if (item.getItemQuantity() <= 0) {
                    removeItem(item);
                }
            }
        }
    }

    public Item findItemById(int itemId) {
        for (Item item : items) {
            if (item.getItemId() == itemId) {
                return item;
            }
        }
        return null;
    }

    public void viewInventory() {
        System.out.println("Inventory:");
        for (Item item : items) {
            item.getItemDetails();
            System.out.println("--------------------");
        }
    }

}
