package project;

public class Vehicle {

    private int vehicleId;
    private int userId;
    private String vehicleNumber;
    private String vehicleType;
    private String model;

    public Vehicle(int vehicleId, int userId,
                   String vehicleNumber, String vehicleType,
                   String model) {

        this.vehicleId = vehicleId;
        this.userId = userId;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.model = model;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getUserId() {
        return userId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getModel() {
        return model;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void displayVehicle() {

        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Owner User ID: " + userId);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Model: " + model);
    }
}