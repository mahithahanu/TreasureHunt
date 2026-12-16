package TreasureHunt;

public class Room {

    private int roomId;
    private String roomName;
    private Monster monster;
    private boolean hasTreasure;
    private boolean isVisited;
    private boolean monsterDefeated;

    public Room(int roomId, String roomName) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.hasTreasure = false;
        this.isVisited = false;
        this.monsterDefeated = false;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public Monster getMonster() {
        return monster;
    }

    public boolean hasTreasure() {
        return hasTreasure;
    }

    public boolean isVisited() {
        return isVisited;
    }

    public boolean isMonsterDefeated() {
        return monsterDefeated;
    }

    public void setTreasure(boolean hasTreasure) {
        this.hasTreasure = hasTreasure;
    }

    public void enterRoom() {
        isVisited = true;
        System.out.println("You entered " + roomName + "!");

        if (hasTreasure) {
            System.out.println("You found the treasure room!");
        }

        if (monster != null && monster.isAlive()) {
            System.out.println("A monster is waiting in this room!");
            monster.getMonsterDetails();
        } else {
            System.out.println("The room is currently safe.");
        }
    }

    public void setMonster(Monster monster) {
        this.monster = monster;
        this.monsterDefeated = false;
    }

    public void markMonsterDefeated() {
        if (monster != null && !monster.isAlive()) {
            monsterDefeated = true;
        }
    }

    public void clearMonster() {
        if (monsterDefeated) {
            monster = null;
        }
    }

    public void displayRoomDetails() {
        System.out.println("\nRoom ID: " + roomId);
        System.out.println("Room Name: " + roomName);
        System.out.println("Visited: " + isVisited);
        System.out.println("Treasure Room: " + hasTreasure);
        System.out.println("Monster Present: " + (monster != null && monster.isAlive()));
    }
}
