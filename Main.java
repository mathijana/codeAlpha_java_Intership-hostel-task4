import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] rooms = {101, 102, 103, 104, 105};
        boolean[] booked = new boolean[5];
        String[] names = new String[5];

        int choice;

        do {
            System.out.println("\nHOTEL RESERVATION SYSTEM");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Room " + rooms[i] + " : "
                            + (booked[i] ? "Booked" : "Available"));
                }
            }

            else if (choice == 2) {
                System.out.print("Enter room number: ");
                int room = sc.nextInt();

                int index = room - 101;

                if (index >= 0 && index < 5 && !booked[index]) {
                    sc.nextLine();

                    System.out.print("Enter your name: ");
                    names[index] = sc.nextLine();

                    booked[index] = true;
                    System.out.println("Room booked successfully!");
                } else {
                    System.out.println("Room not available!");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter room number: ");
                int room = sc.nextInt();

                int index = room - 101;

                if (index >= 0 && index < 5 && booked[index]) {
                    booked[index] = false;
                    names[index] = null;
                    System.out.println("Booking cancelled!");
                } else {
                    System.out.println("Invalid booking!");
                }
            }

            else if (choice == 4) {
                for (int i = 0; i < 5; i++) {
                    if (booked[i]) {
                        System.out.println("Room: " + rooms[i]);
                        System.out.println("Name: " + names[i]);
                    }
                }
            }

            else if (choice == 5) {
                System.out.println("Thank you!");
            }

            else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}