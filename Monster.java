package TreasureHunt;

abstract public class Monster {
    private int monsterId;
    private String monsterName;
    private int monsterHealth;
    private int maxHealth;
    private int attackDamage;
    private int coinReward;
    private boolean isAlive;
    private boolean rewardClaimed = false;

    public Monster(int monsterId, String monsterName, int monsterHealth,int attackDamage, int coinReward) {
        this.monsterId = monsterId;
        this.monsterName = monsterName;
        this.monsterHealth = monsterHealth;
        this.maxHealth = monsterHealth; 
        this.attackDamage = attackDamage;
        this.coinReward = coinReward;
        this.isAlive = true;
    }

    public int getMonsterId() {
        return monsterId;
    }
    public String getMonsterName() {
        return monsterName;
    }
    public int getMonsterHealth() {
        return monsterHealth;
    }
    public int getMaxHealth() {
        return maxHealth;
    }
    public int getAttackDamage() {
        return attackDamage;
    }
    public int getCoinReward() {
        return coinReward;
    }
    public boolean isAlive() {
        return isAlive;
    }

    public void attackPlayer(Player player){
        player.reduceHealth(attackDamage);
        System.out.println(monsterName + " attacks " + player.getPlayerName() + " for " + attackDamage + " damage.");
    }

    public void takeDamage(int damage){
        if(!isAlive){
            System.out.println(monsterName+"Monster is already dead");
            return;
        }
         this.monsterHealth-= damage;
            if (this.monsterHealth <= 0) {
                monsterHealth=0;
                die();
            } else {
                System.out.println(monsterName + " takes " + damage + " damage. Remaining health: " + monsterHealth);
            }
    }

    public void die(){
        this.isAlive = false;
        System.out.println(monsterName + " has been defeated!");
    }

    public void setMonsterHealth(int monsterHealth) {
        this.monsterHealth = monsterHealth;
    }

    public void dropReward(Player player){
        if (player == null || isAlive || rewardClaimed) {
        return;
      }
        player.addCoins(coinReward);
        rewardClaimed=true;
        System.out.println(player.getPlayerName() + " received " + coinReward + " coins from defeating " + monsterName + ".");
    }

    public void getMonsterDetails(){
        System.out.println("monsterId: " + monsterId);
        System.out.println("monsterName: " + monsterName);
        System.out.println("monsterHealth: " + monsterHealth);
        System.out.println("maxHealth: " + maxHealth);
        System.out.println("attackDamage: " + attackDamage);
        System.out.println("coinReward: " + coinReward);
        System.out.println("isAlive: " + isAlive);
    }

}
