package com.cabfare.main;

import java.util.Scanner;

import com.cabfare.model.*;
import com.cabfare.service.DispatchService;
import com.cabfare.dao.*;
import com.cabfare.exception.CabBookingException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DispatchService service = new DispatchService();

        CustomerDAO customerDAO = new CustomerDAO();
        VehicleDAO vehicleDAO = new VehicleDAO();
        DriverDAO driverDAO = new DriverDAO();
        TripDAO tripDAO = new TripDAO();
        ReceiptDAO receiptDAO = new ReceiptDAO();
        FareCollectionDAO fareDAO = new FareCollectionDAO();

        int choice = 0;

        do {

            System.out.println("\n===== CAB FARE CALCULATOR =====");
            System.out.println("1. Register Customer");
            System.out.println("2. Register Vehicle");
            System.out.println("3. Register Driver");
            System.out.println("4. Book Trip");
            System.out.println("5. Display All Trips");
            System.out.println("6. Complete Trip & Generate Receipt");
            System.out.println("7. Fare Collection Report");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

            case 1:

                System.out.print("Customer ID: ");
                String cid = sc.nextLine();

                System.out.print("Full Name: ");
                String name = sc.nextLine();

                System.out.print("Phone: ");
                String phone = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                Customer customer = new Customer(
                        cid, name, phone, email);

                if (customerDAO.insertCustomer(customer)) {
                    service.registerCustomer(customer);
                }

                break;

            case 2:

                System.out.print("Vehicle ID: ");
                String vid = sc.nextLine();

                System.out.print("Registration Number: ");
                String reg = sc.nextLine();

                System.out.print("Model: ");
                String model = sc.nextLine();

                System.out.print("Category (MINI/SEDAN/SUV): ");
                CabCategory category =
                        CabCategory.valueOf(sc.nextLine().toUpperCase());

                Vehicle vehicle = new Vehicle(
                        vid, reg, model, category);

                if (vehicleDAO.insertVehicle(vehicle)) {
                    service.registerVehicle(vehicle);
                }

                break;

            case 3:

                System.out.print("Driver ID: ");
                String did = sc.nextLine();

                System.out.print("Name: ");
                String dname = sc.nextLine();

                System.out.print("License Number: ");
                String license = sc.nextLine();

                System.out.print("Phone: ");
                String dphone = sc.nextLine();

                System.out.print("Vehicle ID: ");
                String dvehicle = sc.nextLine();

                Driver driver = new Driver(
                        did, dname, license, dphone, dvehicle);

                if (driverDAO.insertDriver(driver)) {
                    service.registerDriver(driver);
                }

                break;

            case 4:

                System.out.print("Trip ID: ");
                String tid = sc.nextLine();

                System.out.print("Customer ID: ");
                String tcid = sc.nextLine();

                System.out.print("Pickup Location: ");
                String pickup = sc.nextLine();

                System.out.print("Destination: ");
                String destination = sc.nextLine();

                System.out.print("Distance (KM): ");
                double distance = Double.parseDouble(sc.nextLine());

                System.out.print("Waiting Minutes: ");
                int waiting = Integer.parseInt(sc.nextLine());

                System.out.print("Category (MINI/SEDAN/SUV): ");
                CabCategory tripCategory =
                        CabCategory.valueOf(sc.nextLine().toUpperCase());

                try {

                    Trip trip = service.bookTrip(
                            tid, tcid, pickup, destination,
                            distance, waiting, tripCategory);

                    trip.displayTrip();

                } catch (CabBookingException e) {

                    System.out.println("Booking Failed: "
                            + e.getMessage());
                }

                break;

            case 5:

                service.displayAllTrips();

                break;

            case 6:

                System.out.print("Enter Trip ID: ");
                String completeId = sc.nextLine();

                if (tripDAO.completeTrip(completeId)) {
                    receiptDAO.generateReceipt(completeId);
                }

                break;

            case 7:

                fareDAO.displayTotalCollection();

                break;

            case 8:

                System.out.println("Thank you for using Cab Fare Calculator!");

                break;

            default:

                System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}