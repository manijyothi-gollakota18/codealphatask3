import java.util.ArrayList;

public class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();

    public Hotel() {

        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));
    }

    public void showRooms() {

        for (Room room : rooms) {

            System.out.println(
                    room.roomNumber + " - " +
                            room.category + " - Available: " +
                            room.available);
        }
    }

    public void bookRoom(int number) {

        for (Room room : rooms) {

            if (room.roomNumber == number && room.available) {

                room.available = false;

                System.out.println("Room Booked Successfully!");
                return;
            }
        }

        System.out.println("Room Not Available.");
    }
}