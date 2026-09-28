public class Player {

    String playerName;
    int balance;
    int location;
    boolean inJail;

    public Player(String playerName) {
        this.playerName = playerName;
        this.balance = 1500;
        this.location = 0;
        this.inJail = false;
    }
}