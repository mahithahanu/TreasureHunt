package TreasureHunt;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import TreasureHunt.Creature;
import TreasureHunt.KingGoblin;

public class Dungeon {

    private List<Room> rooms = new ArrayList<>();
    private Random random = new Random();
    private int treasureRoomId;

    public Dungeon() {
        createRooms();
        placeTreasure();
        spawnMonsters();
    }

    public void createRooms() {
        rooms.add(new Room(1, "Shadowfang Realm"));
        rooms.add(new Room(2, "Crystal Cavern"));
        rooms.add(new Room(3, "Forbidden Forest"));
        rooms.add(new Room(4, "Lost Kingdom"));
        rooms.add(new Room(5, "Dragon's Lair"));
        rooms.add(new Room(6, "Dark Abyss"));
        rooms.add(new Room(7, "King's Fortress"));
    }

    public void placeTreasure() {

        treasureRoomId = random.nextInt(7) + 1;

        rooms.get(treasureRoomId - 1).setTreasure(true);

        System.out.println("The treasure has been hidden in one of the seven rooms.");
    }

    public void displayRooms() {

        System.out.println("\n========== DUNGEON ROOMS ==========");

        for (Room room : rooms) {
            System.out.println(room.getRoomId() + ". " + room.getRoomName());
        }
    }

    public void spawnMonsters() {
        for (Room room : rooms) {
            if (room.hasTreasure()) {
                room.setMonster(new KingGoblin(1, "King Goblin", 150, 20, 25));
            } 
            else {
                if (random.nextBoolean()) {
                room.setMonster(new Goblin(2, "Goblin", 70, 10, 15));
            } else {
                room.setMonster(new Creature(5, "Small Monster", 50, 5, 10));
            }
            }
        }
    }

    public Room getRoom(int roomId) {

        if (roomId < 1 || roomId > rooms.size()) {
            System.out.println("Invalid room number!");
            return null;
        }

        return rooms.get(roomId - 1);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public int getTreasureRoomId() {
        return treasureRoomId;
    }
}
