import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        while (true) {

            System.out.println("\nHOTEL RESERVATION SYSTEM");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    hotel.showRooms();
                    break;

                case 2:

                    System.out.print("Enter Room Number: ");

                    int roomNo = sc.nextInt();

                    System.out.println("Payment Successful!");

                    hotel.bookRoom(roomNo);

                    break;

                case 3:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}
