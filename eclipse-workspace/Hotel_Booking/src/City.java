import java.util.ArrayList;
import java.util.List;

public class City {
    String name;
    List<Hotel> hotels;

    public City(String name) {
        this.name = name;
        hotels = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            hotels.add(new Hotel("Hotel" + i));
        }
    }
}
