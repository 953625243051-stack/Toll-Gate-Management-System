package tollgate;

import java.util.Scanner;

public class TollGateManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
        int totalCollection = 0;

        do {
            System.out.println("\n===== TOLL GATE MANAGEMENT SYSTEM =====");
            System.out.println("1. Vehicle Entry");
            System.out.println("2. View Total Collection");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.print("Enter Vehicle Number: ");
                String vehicleNumber = sc.next();

                System.out.println("\nSelect Vehicle Type:");
                System.out.println("1. Bike - Rs.30");
                System.out.println("2. Car - Rs.60");
                System.out.println("3. Bus - Rs.100");
                System.out.println("4. Truck - Rs.150");
                System.out.print("Enter vehicle type: ");

                int type = sc.nextInt();
                int fee = 0;
                String vehicleType = "";

                switch (type) {
                case 1:
                    vehicleType = "Bike";
                    fee = 30;
                    break;
                case 2:
                    vehicleType = "Car";
                    fee = 60;
                    break;
                case 3:
                    vehicleType = "Bus";
                    fee = 100;
                    break;
                case 4:
                    vehicleType = "Truck";
                    fee = 150;
                    break;
                default:
                    System.out.println("Invalid Vehicle Type!");
                    continue;
                }

                totalCollection += fee;

                System.out.println("\n===== TOLL RECEIPT =====");
                System.out.println("Vehicle Number: " + vehicleNumber);
                System.out.println("Vehicle Type: " + vehicleType);
                System.out.println("Toll Fee: Rs." + fee);
                System.out.println("Thank You! Have a Safe Journey.");
                break;

            case 2:
                System.out.println("Total Collection: Rs." + totalCollection);
                break;

            case 3:
                System.out.println("Thank You! System Exited.");
                break;

            default:
                System.out.println("Invalid Choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}