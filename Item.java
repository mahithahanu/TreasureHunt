package TreasureHunt;

abstract class Item{
    private int itemId;
    private String itemName;
    private int itemQuantity;
    private int itemPrice;
    private String itemDescription;

    public Item(int itemId, String itemName, int itemQuantity, int itemPrice, String itemDescription) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.itemQuantity = itemQuantity;
        this.itemPrice = itemPrice;
        this.itemDescription = itemDescription;
    }

    public int getItemId() {
        return itemId;
    }
    public String getItemName() {
        return itemName;
    }
    public int getItemQuantity() {
        return itemQuantity;
    }
    public int getItemPrice() {
        return itemPrice;
    }
    public String getItemDescription() {
        return itemDescription;
    }

    public abstract void useItem();

    public void getItemDetails(){
        System.out.println("itemId: " + itemId);
        System.out.println("itemName: " + itemName);
        System.out.println("itemQuantity: " + itemQuantity);
        System.out.println("itemPrice: " + itemPrice);
        System.out.println("itemDescription: " + itemDescription); 
    }

    public void increaseQuantity(int quantity){
        this.itemQuantity += quantity;
    }

    public void decreaseQuantity(int quantity){
        this.itemQuantity -= quantity;
    }

}
