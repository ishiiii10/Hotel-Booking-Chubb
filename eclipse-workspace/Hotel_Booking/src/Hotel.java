import java.util.ArrayList;
import java.util.List;

public class Hotel {
    String name;
    List<Room> rooms;

    public Hotel(String name) {
        this.name = name;
        rooms = new ArrayList<>();

        String[] types = {"Single", "Double", "Suite"};
        double[] prices = {50, 100, 200};

        for (int i = 0; i < 20; i++) {
            rooms.add(new Room(types[i % 3], prices[i % 3]));
        }
    }

    public Room bookRoom(String type) {
        for (Room r : rooms) {
            if (!r.booked && r.type.equalsIgnoreCase(type)) {
                r.booked = true;
                return r;
            }
        }
        return null;
    }
}
