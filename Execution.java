
package project;

import java.util.ArrayList;
import java.util.Scanner;

public class Execution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        VehicleService vehicleService = new VehicleService();
        Bill bill = new Bill();

        ArrayList<Service> services = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== VEHICLE SERVICE MANAGEMENT SYSTEM =====");
            System.out.println("1. User Management");
            System.out.println("2. Vehicle Management");
            System.out.println("3. Add Vehicle Service");
            System.out.println("4. View Service Records");
            System.out.println("5. Update Service Status");
            System.out.println("6. Delete Service Record");
            System.out.println("7. Generate Bill");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    int userChoice;

                    do {

                        System.out.println("\n===== USER MANAGEMENT =====");
                        System.out.println("1. Add User");
                        System.out.println("2. View Users");
                        System.out.println("3. Search User");
                        System.out.println("4. Update User");
                        System.out.println("5. Delete User");
                        System.out.println("6. Back");
                        System.out.print("Enter your choice: ");

                        userChoice = Integer.parseInt(sc.nextLine());

                        switch (userChoice) {

                            case 1:

                                System.out.print("Enter User ID: ");
                                int userId = Integer.parseInt(sc.nextLine());

                                System.out.print("Enter User Name: ");
                                String userName = sc.nextLine();

                                System.out.print("Enter Mobile Number: ");
                                String mobileNumber = sc.nextLine();

                                System.out.print("Enter Address: ");
                                String address = sc.nextLine();

                                User user = new User(
                                        userId, userName,
                                        mobileNumber, address
                                );

                                userService.addUser(user);
                                break;

                            case 2:

                                userService.viewUsers();
                                break;

                            case 3:

                                System.out.print("Enter User ID to search: ");
                                int searchUserId = Integer.parseInt(sc.nextLine());

                                User foundUser = userService.searchUser(searchUserId);

                                if (foundUser != null) {
                                    foundUser.displayUser();
                                } else {
                                    System.out.println("User not found.");
                                }
                                break;

                            case 4:

                                System.out.print("Enter User ID to update: ");
                                int updateUserId = Integer.parseInt(sc.nextLine());

                                System.out.print("Enter New User Name: ");
                                String newUserName = sc.nextLine();

                                System.out.print("Enter New Mobile Number: ");
                                String newMobileNumber = sc.nextLine();

                                System.out.print("Enter New Address: ");
                                String newAddress = sc.nextLine();

                                userService.updateUser(
                                        updateUserId,
                                        newUserName,
                                        newMobileNumber,
                                        newAddress
                                );
                                break;

                            case 5:

                                System.out.print("Enter User ID to delete: ");
                                int deleteUserId = Integer.parseInt(sc.nextLine());

                                if (userService.searchUser(deleteUserId) == null) {
                                    System.out.println("User not found.");
                                    break;
                                }

                                ArrayList<Integer> deletedVehicleIds =
                                        vehicleService.deleteVehiclesByUserId(deleteUserId);

                                services.removeIf(s ->
                                        deletedVehicleIds.contains(s.getVehicleId())
                                );

                                userService.deleteUser(deleteUserId);

                                System.out.println(
                                        "Related vehicles and service records deleted."
                                );
                                break;

                            case 6:

                                System.out.println("Returning to Main Menu.");
                                break;

                            default:

                                System.out.println("Invalid choice.");
                        }

                    } while (userChoice != 6);

                    break;

                case 2:

                    int vehicleChoice;

                    do {

                        System.out.println("\n===== VEHICLE MANAGEMENT =====");
                        System.out.println("1. Add Vehicle");
                        System.out.println("2. View Vehicles");
                        System.out.println("3. Search Vehicle");
                        System.out.println("4. Update Vehicle");
                        System.out.println("5. Delete Vehicle");
                        System.out.println("6. Back");
                        System.out.print("Enter your choice: ");

                        vehicleChoice = Integer.parseInt(sc.nextLine());

                        switch (vehicleChoice) {

                            case 1:

                                System.out.print("Enter Owner User ID: ");
                                int ownerUserId = Integer.parseInt(sc.nextLine());

                                User vehicleOwner = userService.searchUser(ownerUserId);

                                if (vehicleOwner == null) {
                                    System.out.println("User not found. Add the user first.");
                                    break;
                                }

                                int vehicleId = vehicleService.generateVehicleId();

                                System.out.println("Generated Vehicle ID: " + vehicleId);

                                System.out.print("Enter Vehicle Number: ");
                                String vehicleNumber = sc.nextLine();

                                System.out.println("\nSelect Vehicle Type:");
                                System.out.println("1. Car");
                                System.out.println("2. Bike");
                                System.out.println("3. Scooter");
                                System.out.println("4. Truck");
                                System.out.println("5. Bus");
                                System.out.println("6. Auto Rickshaw");
                                System.out.print("Enter choice: ");

                                int typeChoice = Integer.parseInt(sc.nextLine());

                                String vehicleType = "";

                                switch (typeChoice) {

                                    case 1:
                                        vehicleType = "Car";
                                        break;

                                    case 2:
                                        vehicleType = "Bike";
                                        break;

                                    case 3:
                                        vehicleType = "Scooter";
                                        break;

                                    case 4:
                                        vehicleType = "Truck";
                                        break;

                                    case 5:
                                        vehicleType = "Bus";
                                        break;

                                    case 6:
                                        vehicleType = "Auto Rickshaw";
                                        break;

                                    default:
                                        System.out.println("Invalid vehicle type.");
                                        break;
                                }

                                if (typeChoice < 1 || typeChoice > 6) {
                                    break;
                                }

                                System.out.print("Enter Model: ");
                                String model = sc.nextLine();

                                Vehicle vehicle = new Vehicle(
                                        vehicleId,
                                        ownerUserId,
                                        vehicleNumber,
                                        vehicleType,
                                        model
                                );

                                vehicleService.addVehicle(vehicle);
                                break;

                            case 2:

                                vehicleService.viewVehicles();
                                break;

                            case 3:

                                System.out.print("Enter Vehicle ID to search: ");
                                int searchVehicleId = Integer.parseInt(sc.nextLine());

                                Vehicle foundVehicle =
                                        vehicleService.searchVehicle(searchVehicleId);

                                if (foundVehicle != null) {
                                    foundVehicle.displayVehicle();
                                } else {
                                    System.out.println("Vehicle not found.");
                                }
                                break;

                            case 4:

                                System.out.print("Enter Vehicle ID to update: ");
                                int updateVehicleId = Integer.parseInt(sc.nextLine());

                                System.out.print("Enter New Vehicle Number: ");
                                String newVehicleNumber = sc.nextLine();

                                System.out.println("Select New Vehicle Type:");
                                System.out.println("1. Car");
                                System.out.println("2. Bike");
                                System.out.println("3. Scooter");
                                System.out.println("4. Truck");
                                System.out.println("5. Bus");
                                System.out.println("6. Auto Rickshaw");
                                System.out.print("Enter choice: ");

                                int newTypeChoice = Integer.parseInt(sc.nextLine());

                                String newVehicleType = "";

                                switch (newTypeChoice) {

                                    case 1:
                                        newVehicleType = "Car";
                                        break;

                                    case 2:
                                        newVehicleType = "Bike";
                                        break;

                                    case 3:
                                        newVehicleType = "Scooter";
                                        break;

                                    case 4:
                                        newVehicleType = "Truck";
                                        break;

                                    case 5:
                                        newVehicleType = "Bus";
                                        break;

                                    case 6:
                                        newVehicleType = "Auto Rickshaw";
                                        break;

                                    default:
                                        System.out.println("Invalid vehicle type.");
                                        break;
                                }

                                if (newTypeChoice < 1 || newTypeChoice > 6) {
                                    break;
                                }

                                System.out.print("Enter New Model: ");
                                String newModel = sc.nextLine();

                                vehicleService.updateVehicle(
                                        updateVehicleId,
                                        newVehicleNumber,
                                        newVehicleType,
                                        newModel
                                );
                                break;

                            case 5:

                                System.out.print("Enter Vehicle ID to delete: ");
                                int deleteVehicleId = Integer.parseInt(sc.nextLine());

                                if (vehicleService.searchVehicle(deleteVehicleId) == null) {
                                    System.out.println("Vehicle not found.");
                                    break;
                                }

                                services.removeIf(s ->
                                        s.getVehicleId() == deleteVehicleId
                                );

                                vehicleService.deleteVehicle(deleteVehicleId);

                                System.out.println("Related service records deleted.");
                                break;

                            case 6:

                                System.out.println("Returning to Main Menu.");
                                break;

                            default:

                                System.out.println("Invalid choice.");
                        }

                    } while (vehicleChoice != 6);

                    break;

                case 3:

                    System.out.print("Enter Vehicle ID: ");
                    int serviceVehicleId = Integer.parseInt(sc.nextLine());

                    Vehicle serviceVehicle =
                            vehicleService.searchVehicle(serviceVehicleId);

                    if (serviceVehicle == null) {
                        System.out.println("Vehicle not found.");
                        break;
                    }

                    System.out.println("\nSelect Service:");
                    System.out.println("1. Oil Change");
                    System.out.println("2. Washing");
                    System.out.println("3. General Service");
                    System.out.println("4. Brake Repair");
                    System.out.print("Enter choice: ");

                    int serviceChoice = Integer.parseInt(sc.nextLine());

                    String serviceType = "";

                    switch (serviceChoice) {

                        case 1:
                            serviceType = "Oil Change";
                            break;

                        case 2:
                            serviceType = "Washing";
                            break;

                        case 3:
                            serviceType = "General Service";
                            break;

                        case 4:
                            serviceType = "Brake Repair";
                            break;

                        default:
                            System.out.println("Invalid service choice.");
                            break;
                    }

                    if (serviceChoice < 1 || serviceChoice > 4) {
                        break;
                    }

                    Service service = new Service(
                            serviceVehicleId,
                            serviceVehicle.getVehicleType(),
                            serviceType
                    );

                    services.add(service);

                    System.out.println("Service added successfully.");
                    System.out.println("Generated Service ID: " + service.getServiceId());
                    System.out.println("Service Cost: Rs. " + service.getServiceCost());

                    break;

                case 4:

                    if (services.isEmpty()) {
                        System.out.println("No service records found.");
                    } else {

                        for (Service s : services) {
                            s.displayService();
                            System.out.println("----------------------");
                        }
                    }

                    break;

                case 5:

                    System.out.print("Enter Service ID to update: ");
                    int updateServiceId = Integer.parseInt(sc.nextLine());

                    boolean serviceFound = false;

                    for (Service s : services) {

                        if (s.getServiceId() == updateServiceId) {

                            System.out.println("1. Pending");
                            System.out.println("2. In Progress");
                            System.out.println("3. Completed");
                            System.out.print("Select New Status: ");

                            int statusChoice = Integer.parseInt(sc.nextLine());

                            String status = "";

                            switch (statusChoice) {

                                case 1:
                                    status = "Pending";
                                    break;

                                case 2:
                                    status = "In Progress";
                                    break;

                                case 3:
                                    status = "Completed";
                                    break;

                                default:
                                    System.out.println("Invalid status choice.");
                                    break;
                            }

                            if (statusChoice < 1 || statusChoice > 3) {
                                serviceFound = true;
                                break;
                            }

                            s.setServiceStatus(status);
                            System.out.println("Service status updated successfully.");

                            serviceFound = true;
                            break;
                        }
                    }

                    if (!serviceFound) {
                        System.out.println("Service record not found.");
                    }

                    break;

                case 6:

                    System.out.print("Enter Service ID to delete: ");
                    int deleteServiceId = Integer.parseInt(sc.nextLine());

                    boolean deleted = false;

                    for (int i = 0; i < services.size(); i++) {

                        if (services.get(i).getServiceId() == deleteServiceId) {

                            services.remove(i);
                            System.out.println("Service record deleted successfully.");

                            deleted = true;
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Service record not found.");
                    }

                    break;

                case 7:

                    System.out.print("Enter User ID to generate bill: ");
                    int billUserId = Integer.parseInt(sc.nextLine());

                    User billUser = userService.searchUser(billUserId);

                    if (billUser == null) {
                        System.out.println("User not found.");
                        break;
                    }

                    ArrayList<Vehicle> userVehicles =
                            vehicleService.getUserVehicles(billUserId);

                    if (userVehicles.isEmpty()) {
                        System.out.println("No vehicles found for this user.");
                        break;
                    }

                    boolean hasServices = false;

                    for (Service s : services) {

                        for (Vehicle v : userVehicles) {

                            if (s.getVehicleId() == v.getVehicleId()) {
                                hasServices = true;
                                break;
                            }
                        }

                        if (hasServices) {
                            break;
                        }
                    }

                    if (!hasServices) {
                        System.out.println("No service records found for this user.");
                        break;
                    }

                    bill.generateBill(billUser, userVehicles, services);

                    break;

                case 8:

                    System.out.println("Thank you for using Vehicle Service Management System.");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 8);

        sc.close();
    }
}
