
package project;

import java.util.ArrayList;

public class Bill {

    public void generateBill(User user, ArrayList<Vehicle> vehicles,
                             ArrayList<Service> services) {

        double totalAmount = 0;

        System.out.println("\n================================");
        System.out.println("       VEHICLE SERVICE BILL");
        System.out.println("================================");

        System.out.println("User ID: " + user.getUserId());
        System.out.println("Owner Name: " + user.getUserName());
        System.out.println("Mobile Number: " + user.getMobileNumber());

        System.out.println("================================");

        for (Vehicle vehicle : vehicles) {

            double vehicleTotal = 0;
            boolean hasServices = false;

            for (Service s : services) {

                if (s.getVehicleId() == vehicle.getVehicleId()) {
                    hasServices = true;
                    break;
                }
            }

            if (hasServices) {

                System.out.println("\nVehicle ID: " + vehicle.getVehicleId());
                System.out.println("Vehicle Number: " + vehicle.getVehicleNumber());
                System.out.println("Vehicle Type: " + vehicle.getVehicleType());
                System.out.println("Model: " + vehicle.getModel());

                System.out.println("Selected Services:");

                for (Service s : services) {

                    if (s.getVehicleId() == vehicle.getVehicleId()) {

                        System.out.println(
                                s.getServiceType() + " - Rs. " + s.getServiceCost()
                        );

                        vehicleTotal += s.getServiceCost();
                    }
                }

                System.out.println("Vehicle Total: Rs. " + vehicleTotal);

                totalAmount += vehicleTotal;

                System.out.println("--------------------------------");
            }
        }

        System.out.println("COMPLETE BILL AMOUNT: Rs. " + totalAmount);
        System.out.println("================================");
        System.out.println("Thank you for visiting!");
    }
}
