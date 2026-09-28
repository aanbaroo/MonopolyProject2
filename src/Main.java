
import java.util.Scanner;
import java.util.Random;
import java.io.File;
import java.io.PrintWriter;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        Board board = new Board();

        System.out.println("Welcome to Monopoly!");
        System.out.println("1. New Game");
        System.out.println("2. Load Game");
        System.out.print("Choose: ");

        String start = sc.nextLine();
        int turn = 0;

        if (start.equals("2")) {

            try {
                Scanner file = new Scanner(new File("monopoly_save.txt"));

                turn = Integer.parseInt(file.nextLine());
                int total = Integer.parseInt(file.nextLine());

                for (int i = 0; i < total; i++) {

                    Player p = new Player(file.nextLine());

                    p.balance = Integer.parseInt(file.nextLine());
                    p.location = Integer.parseInt(file.nextLine());
                    p.inJail = Boolean.parseBoolean(file.nextLine());

                    board.playerList.add(p);
                }

                for (int i = 0; i < board.propertyList.size(); i++) {

                    int owner = Integer.parseInt(file.nextLine());

                    Property land = board.propertyList.get(i);

                    if (land != null && owner >= 0) {
                        land.owner = board.playerList.get(owner);
                    }
                }

                file.close();
                System.out.println("Game loaded!");

            } catch (Exception e) {
                System.out.println("Could not load game.");
                sc.close();
                return;
            }

        } else {

            System.out.print("First player name: ");
            Player p1 = new Player(sc.nextLine());

            System.out.print("Second player name: ");
            Player p2 = new Player(sc.nextLine());

            board.playerList.add(p1);
            board.playerList.add(p2);
        }

        boolean gameOn = true;

        while (gameOn) {

            Player p = board.playerList.get(turn);

            if (p.balance > 0) {

                System.out.println();
                System.out.println("Turn: " + p.playerName);
                System.out.println("Balance: $" + p.balance);

                int doubles = 0;
                boolean rollAgain = true;

                if (p.inJail) {

                    p.balance -= 50;
                    p.inJail = false;

                    System.out.println("Paid $50 to leave jail.");
                }

                while (rollAgain && p.balance > 0) {

                    System.out.println("Press Enter to roll");
                    sc.nextLine();

                    int d1 = rand.nextInt(6) + 1;
                    int d2 = rand.nextInt(6) + 1;

                    System.out.println("You rolled " + d1 + " and " + d2);

                    if (d1 == d2) {
                        doubles++;
                        System.out.println("Doubles!");
                    } else {
                        doubles = 0;
                    }

                    if (doubles == 3) {

                        p.location = 6;
                        p.inJail = true;
                        rollAgain = false;

                        System.out.println("Three doubles! Go to jail.");

                    } else {

                        int move = d1 + d2;

                        p.location += move;

                        if (p.location >= board.propertyList.size()) {

                            p.location -= board.propertyList.size();
                            p.balance += 200;

                            System.out.println("Passed GO! +$200");
                        }

                        if (p.location == 14) {

                            p.location = 6;
                            p.inJail = true;
                            rollAgain = false;

                            System.out.println("Go to jail!");
                        }

                        System.out.println("Your position: " + p.location);

                        if (d1 != d2) {
                            rollAgain = false;
                        }
                    }

                    if (!p.inJail) {

                        Property property = board.propertyList.get(p.location);

                        if (property != null) {

                            System.out.println("Property: " + property.name);

                            if (property.owner == null) {

                                System.out.println("Price: $" + property.price);
                                System.out.print("Buy this property? Y/N: ");

                                String answer = sc.nextLine();

                                if (answer.equalsIgnoreCase("Y")) {

                                    if (p.balance > property.price) {

                                        p.balance -= property.price;
                                        property.owner = p;

                                        System.out.println("You bought " + property.name);
                                        System.out.println("Money left: $" + p.balance);

                                    } else {
                                        System.out.println("Not enough money!");
                                    }
                                }

                            } else if (property.owner != p) {

                                System.out.println("Owner: " + property.owner.playerName);
                                System.out.println("Rent: $" + property.rent);

                                p.balance -= property.rent;
                                property.owner.balance += property.rent;

                                System.out.println("Money left: $" + p.balance);
                            }
                        }
                    }
                }
            }

            if (p.balance <= 0) {

                System.out.println(p.playerName + " is bankrupt!");

                for (int j = 0; j < board.propertyList.size(); j++) {

                    Property land = board.propertyList.get(j);

                    if (land != null && land.owner == p) {
                        land.owner = null;
                    }
                }

                System.out.println("All properties are now unowned.");
            }

            System.out.println();
            System.out.println("1. Next Turn");
            System.out.println("2. Save Game");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine();

            if (choice.equals("1")) {

                turn = (turn + 1) % board.playerList.size();

            } else if (choice.equals("2")) {

                try {

                    PrintWriter file = new PrintWriter("monopoly_save.txt");

                    int next = (turn + 1) % board.playerList.size();

                    file.println(next);
                    file.println(board.playerList.size());

                    for (Player player : board.playerList) {

                        file.println(player.playerName);
                        file.println(player.balance);
                        file.println(player.location);
                        file.println(player.inJail);
                    }

                    for (Property land : board.propertyList) {

                        int owner = -1;

                        if (land != null && land.owner != null) {
                            owner = board.playerList.indexOf(land.owner);
                        }

                        file.println(owner);
                    }

                    file.close();

                    System.out.println("Game saved!");
                    gameOn = false;

                } catch (Exception e) {
                    System.out.println("Error saving game.");
                }

            } else if (choice.equals("3")) {

                gameOn = false;
            }
        }

        System.out.println("Thanks for playing!");
        sc.close();
    }
}
