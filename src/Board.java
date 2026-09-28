import java.util.ArrayList;

public class Board {

    ArrayList<Property> propertyList = new ArrayList<Property>();
    ArrayList<Player> playerList = new ArrayList<Player>();

    public Board() {

        propertyList.add(null);

        propertyList.add(new Property("Mediterranean", 60, 2));
        propertyList.add(new Property("Baltic", 60, 4));
        propertyList.add(new Property("Oriental", 100, 6));
        propertyList.add(new Property("Vermont", 100, 6));
        propertyList.add(new Property("Connecticut", 120, 8));

        propertyList.add(null);

        propertyList.add(new Property("St Charles", 140, 10));
        propertyList.add(new Property("States", 140, 10));
        propertyList.add(new Property("Virginia", 160, 12));

        propertyList.add(null);

        propertyList.add(new Property("Kentucky", 220, 18));
        propertyList.add(new Property("Indiana", 220, 18));
        propertyList.add(new Property("Illinois", 240, 20));

        propertyList.add(null);

        propertyList.add(new Property("Pacific", 300, 26));
        propertyList.add(new Property("North Carolina", 300, 26));
        propertyList.add(new Property("Pennsylvania", 320, 28));
        propertyList.add(new Property("Park Place", 350, 35));
        propertyList.add(new Property("Boardwalk", 400, 50));
    }
}