
package project;

import java.util.ArrayList;

public class VehicleService {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private int nextVehicleId = 1;

    public int generateVehicleId() {
        return nextVehicleId++;
    }

    public void addVehicle(Vehicle vehicle) {

        for (Vehicle v : vehicles) {

            if (v.getVehicleNumber().equalsIgnoreCase(vehicle.getVehicleNumber())) {
                System.out.println("Vehicle number already exists.");
                return;
            }
        }

        vehicles.add(vehicle);
        System.out.println("Vehicle added successfully.");
    }

    public void viewVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        for (Vehicle v : vehicles) {
            v.displayVehicle();
            System.out.println("----------------------");
        }
    }

    public Vehicle searchVehicle(int vehicleId) {

        for (Vehicle v : vehicles) {

            if (v.getVehicleId() == vehicleId) {
                return v;
            }
        }

        return null;
    }

    public void updateVehicle(int vehicleId, String vehicleNumber,
                              String vehicleType, String model) {

        Vehicle v = searchVehicle(vehicleId);

        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        for (Vehicle other : vehicles) {

            if (other.getVehicleId() != vehicleId &&
                other.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {

                System.out.println("Vehicle number already exists.");
                return;
            }
        }

        v.setVehicleNumber(vehicleNumber);
        v.setVehicleType(vehicleType);
        v.setModel(model);

        System.out.println("Vehicle updated successfully.");
    }

    public void deleteVehicle(int vehicleId) {

        Vehicle v = searchVehicle(vehicleId);

        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        vehicles.remove(v);
        System.out.println("Vehicle deleted successfully.");
    }

    public ArrayList<Integer> deleteVehiclesByUserId(int userId) {

        ArrayList<Integer> deletedVehicleIds = new ArrayList<>();

        for (int i = vehicles.size() - 1; i >= 0; i--) {

            Vehicle v = vehicles.get(i);

            if (v.getUserId() == userId) {
                deletedVehicleIds.add(v.getVehicleId());
                vehicles.remove(i);
            }
        }

        return deletedVehicleIds;
    }

    public ArrayList<Vehicle> getUserVehicles(int userId) {

        ArrayList<Vehicle> userVehicles = new ArrayList<>();

        for (Vehicle v : vehicles) {

            if (v.getUserId() == userId) {
                userVehicles.add(v);
            }
        }

        return userVehicles;
    }

    public boolean hasUserVehicle(int userId) {

        for (Vehicle v : vehicles) {

            if (v.getUserId() == userId) {
                return true;
            }
        }

        return false;
    }

    public void viewUserVehicles(int userId) {

        boolean found = false;

        for (Vehicle v : vehicles) {

            if (v.getUserId() == userId) {
                v.displayVehicle();
                System.out.println("----------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No vehicles found for this user.");
        }
    }
}
