package TreasureHunt;

import java.util.InputMismatchException;
import java.util.Scanner;

import TreasureHunt.Combat;
import TreasureHunt.Player;
import TreasureHunt.Shop;

public class Game {
    Scanner sc = new Scanner(System.in);
    private Player player;
    private Shop shop;
    private boolean stillPlaying;
    private Dungeon dungeon;
    private boolean gameWon = false;

    public void setGameWon() {
        gameWon = true;
    }

    public void startGame() {
        stillPlaying = true;
        while (stillPlaying) {
            try {
                System.out.println("========Treasure Hunt=========");
                System.out.println("1.Start Game");
                System.out.println("2.Exit");
                System.out.println("====Enter your choice====");
                int choice = sc.nextInt();
                switch ((choice)) {
                    case 1:
                        System.out.println("starting the Game...");
                        createPlayer();
                        playGame();
                        break;
                    case 2:
                        stillPlaying = false;
                        System.out.println("Game stopped!!!");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid coice.please enter number");
            }
        }
    }

    public void createPlayer() {
        System.out.println("Enter your name");
        String name = sc.next();
        if (name.isEmpty()) {
            System.out.println("Player name cannot be empty so please enter");
            return;
        }
        player = new Player(1, name, 50);
        shop = new Shop();
        dungeon = new Dungeon();
        System.out.println("!!!! Welcome " + name + "!!!!");

        player.viewHealth();
        player.viewCoins();
        SaveDataToFile save = new SaveDataToFile(player);
        save.saveData();
        save.readData();
    }

    private void playGame() {
        boolean playing = true;

        while (playing && player.getPlayerHealth() > 0 && !gameWon) {
            try {
                System.out.println("========== GAME MENU ==========");
                System.out.println("1. View Health");
                System.out.println("2. View Coins");
                System.out.println("3. View Inventory");
                System.out.println("4. Visit Shop");
                System.out.println("5.Enter Room");
                System.out.println("6. Exit Game");

                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        player.viewHealth();
                        break;

                    case 2:
                        player.viewCoins();
                        break;

                    case 3:
                        player.getInventory().viewInventory();
                        break;

                    case 4:
                        visitShop();
                        break;
                    case 5:
                        dungeon.displayRooms();
                        System.out.println("Enter room number:");
                        int roomId = sc.nextInt();
                        exploreRoom(roomId);
                        break;
                    case 6:
                        playing = false;
                        System.out.println("Leaving the game...");
                        break;
                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }
        }

        if (player.getPlayerHealth() <= 0) {
            System.out.println("Game Over!");
        }
    }

    private void visitShop() {
        boolean shopping = true;

        while (shopping) {
            try {
                shop.displayShopItems();

                System.out.println("Your coins: " + player.getCoins());
                System.out.println("Enter item ID to purchase or 0 to exit shop:");

                int itemId = sc.nextInt();

                if (itemId == 0) {
                    shopping = false;
                } else {
                    shop.purchaseItem(player, itemId);
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }
        }
    }

    public void exploreRoom(int roomId) {

        try {
            Room room = dungeon.getRoom(roomId);

            room.enterRoom();

            if (room.getMonster().isAlive()) {
                Combat combat = new Combat(player, room.getMonster(), this);
                combat.startCombat();
            }

            if (gameWon) {
                return;
            }

            if (player.getPlayerHealth() <= 0) {
                System.out.println("Game Over!");
                return;
            }

            if (room.hasTreasure() && !gameWon) {
                System.out.println("You must defeat the King of Goblins to obtain the treasure!");
            }

        } catch (NullPointerException e) {
            System.out.println("Room or monster is not available!");
        }
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.startGame();
    }

}