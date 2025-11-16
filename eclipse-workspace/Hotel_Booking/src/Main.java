import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<City> cities = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            cities.add(new City("City" + i));
        }

        boolean moreBooking = true;
        while (moreBooking) {
            System.out.println("\nSelect a city:");
            for (int i = 0; i < cities.size(); i++) {
                System.out.println((i + 1) + ". " + cities.get(i).name);
            }
            int cityIndex = sc.nextInt() - 1;

            City city = cities.get(cityIndex);
            System.out.println("\nSelect a hotel in " + city.name + ":");
            for (int i = 0; i < city.hotels.size(); i++) {
                System.out.println((i + 1) + ". " + city.hotels.get(i).name);
            }
            int hotelIndex = sc.nextInt() - 1;

            System.out.print("Enter room type (Single/Double/Suite): ");
            String type = sc.next();

            Room booked = city.hotels.get(hotelIndex).bookRoom(type);
            if (booked != null) {
                System.out.println("\n✅ Room booked successfully!");
                System.out.println("Type: " + booked.type + " | Price: $" + booked.price);
            } else {
                System.out.println("\n❌ No " + type + " rooms available.");
            }

            System.out.print("\nDo you want to book another room? (yes/no): ");
            moreBooking = sc.next().equalsIgnoreCase("yes");
        }

        System.out.println("\nThank you for booking!");
        sc.close();
    }
}
