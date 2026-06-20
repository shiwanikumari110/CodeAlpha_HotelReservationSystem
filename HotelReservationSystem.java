import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean[] rooms = new boolean[5];

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nRoom Status:");
                    for (int i = 0; i < rooms.length; i++) {
                        if (rooms[i]) {
                            System.out.println("Room " + (i + 1) + " : Booked");
                        } else {
                            System.out.println("Room " + (i + 1) + " : Available");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter room number (1-5): ");
                    int bookRoom = sc.nextInt();

                    if (bookRoom >= 1 && bookRoom <= 5) {
                        if (!rooms[bookRoom - 1]) {
                            rooms[bookRoom - 1] = true;
                            System.out.println("Room booked successfully!");
                        } else {
                            System.out.println("Room already booked.");
                        }
                    } else {
                        System.out.println("Invalid room number.");
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int cancelRoom = sc.nextInt();

                    if (cancelRoom >= 1 && cancelRoom <= 5) {
                        if (rooms[cancelRoom - 1]) {
                            rooms[cancelRoom - 1] = false;
                            System.out.println("Booking cancelled successfully!");
                        } else {
                            System.out.println("Room is not booked.");
                        }
                    } else {
                        System.out.println("Invalid room number.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}