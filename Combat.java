
package TreasureHunt;

import java.util.Scanner;

public class Combat {

    private Player player;
    private Monster monster;
    private boolean isCombatActive;
    private Scanner sc = new Scanner(System.in);
    private Game game;

    public Combat(Player player, Monster monster, Game game) {
        this.player = player;
        this.monster = monster;
        this.game = game;
        this.isCombatActive = false;
    }

    public void startCombat() {

        if (!playerIsAlive() || !monster.isAlive()) {
            System.out.println("Cannot start combat!");
            return;
        }

        isCombatActive = true;

        System.out.println("========== COMBAT STARTED ==========");
        System.out.println(player.getPlayerName() + " vs " + monster.getMonsterName());

        while (isCombatActive) {
            System.out.println("1. Attack");
            System.out.println("2. Use Potion");
            System.out.println("3. Equip Weapon");
            System.out.println("4. Run Away");
            System.out.println("Enter your choice");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    playerAttack();
                    if (isCombatActive) {
                        monsterAttack();
                    }
                    break;

                case 2:
                    player.getInventory().viewInventory();
                    System.out.println("Enter the Potion ID:");
                    int itemId = sc.nextInt();

                    Item item = player.getInventory().findItemById(itemId);

                    if (item instanceof Potion) {
                        usePotion((Potion) item);
                        if (isCombatActive) {
                            monsterAttack();
                        }
                    } else {
                        System.out.println("Invalid item ID or not a potion!");
                    }
                    break;

                case 3:
                    player.getInventory().viewInventory();
                    System.out.println("Enter the weapon item ID:");
                    itemId = sc.nextInt();

                    item = player.getInventory().findItemById(itemId);

                    if (item instanceof Weapon) {
                        player.equipWeapon((Weapon) item);
                        if (isCombatActive) {
                            monsterAttack();
                        }
                    } else {
                        System.out.println("Invalid item ID or not a weapon!");
                    }
                    break;

                case 4:
                    System.out.println("You escaped from the monster!");
                    isCombatActive = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public void playerAttack() {
        if (!isCombatActive) return;

        int damage = player.getAttackDamage();
        monster.takeDamage(damage);

        System.out.println("You dealt " + damage + " damage!");

        checkCombatStatus();
    }

    public void monsterAttack() {
        if (!isCombatActive) return;

        if (monster.isAlive()) {
            monster.attackPlayer(player);
        }

        checkCombatStatus();
    }

    public void usePotion(Potion potion) {
        if (!isCombatActive || potion == null) return;

        player.getInventory().useItem(potion);
    }

    public void checkCombatStatus() {

        if (!playerIsAlive()) {
            System.out.println("You have been defeated!");
            endCombat();
        } 
        else if (!monster.isAlive()) {
            System.out.println("You defeated " + monster.getMonsterName() + "!");

            if (monster instanceof KingGoblin) {
                System.out.println("Congratulations! You defeated the King Goblin!");
                System.out.println("YOU WON THE TREASURE HUNT!");

                game.setGameWon();
            }

            endCombat();
        }
    }

    public void endCombat() {
        if (!isCombatActive) return;

        isCombatActive = false;

        if (monster.isAlive()) {
            System.out.println("Combat ended. You escaped!");
        } else {
            monster.dropReward(player);
            System.out.println("Combat ended. You won!");
        }
    }

    private boolean playerIsAlive() {
        return player.getPlayerHealth() > 0;
    }
}
