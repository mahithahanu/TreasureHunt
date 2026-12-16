package TreasureHunt;

public class Player {
    private int playerId;
    private String playerName;
    private int playerHealth;
    private int maxHealth;
    private int coins;
    Inventory inventory;
    Weapon weapon;
    private int baseAttack = 20;

    public Player(int playerId, String playerName, int coins) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.playerHealth = 100;
        this.maxHealth = 100;
        this.coins = coins;
        this.inventory = new Inventory(coins);
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getPlayerHealth() {
        return playerHealth;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCoins() {
        return coins;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getAttackDamage() {
        int damage = baseAttack;
        if (weapon != null) {
            damage += weapon.getDamage();
        }
        System.out.println(damage);
        return damage;
    }

    public void addHealth(int amount) {
        this.playerHealth += amount;
        if (this.playerHealth > this.maxHealth) {
            this.playerHealth = this.maxHealth;
        }
    }

    public void reduceHealth(int damage) {
        if (damage <= 0 || playerHealth <= 0) {
            return;
        }
        playerHealth -= damage;
        if (playerHealth <= 0) {
            playerHealth = 0;
            System.out.println("Player " + playerName + " has been defeated!");
        }
    }

    public void viewHealth() {
        System.out.println("Player " + playerName + " has " + playerHealth + "/" + maxHealth + " health.");
    }

    public void addCoins(int reward) {
        this.coins += reward;
    }

    public void reduceCoins(int price) {
        this.coins -= price;
    }

    public void viewCoins() {
        System.out.println("Player " + playerName + " has " + coins + " coins.");
    }

    public void equipWeapon(Weapon weapon) {
        if (weapon == null || !inventory.containsItem(weapon)) {
            System.out.println("Weapon not found in inventory!");
            return;
        }

        this.weapon = weapon;
        System.out.println(weapon.getItemName() + " equipped!");
    }
}
