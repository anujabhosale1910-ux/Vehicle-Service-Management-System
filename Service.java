
package project;

public class Service {

    private static int nextServiceId = 1;

    private int serviceId;
    private int vehicleId;
    private String vehicleType;
    private String serviceType;
    private String serviceStatus;
    private double serviceCost;

    public Service(int vehicleId, String vehicleType, String serviceType) {

        this.serviceId = nextServiceId++;
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.serviceType = serviceType;
        this.serviceStatus = "Pending";

        calculateServiceCost();
    }

    public int getServiceId() {
        return serviceId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getServiceStatus() {
        return serviceStatus;
    }

    public double getServiceCost() {
        return serviceCost;
    }

    public void setServiceStatus(String serviceStatus) {
        this.serviceStatus = serviceStatus;
    }

    private void calculateServiceCost() {

        if (vehicleType.equalsIgnoreCase("Car")) {

            if (serviceType.equalsIgnoreCase("Oil Change"))
                serviceCost = 1500;
            else if (serviceType.equalsIgnoreCase("Washing"))
                serviceCost = 300;
            else if (serviceType.equalsIgnoreCase("General Service"))
                serviceCost = 2500;
            else if (serviceType.equalsIgnoreCase("Brake Repair"))
                serviceCost = 1200;

        } else if (vehicleType.equalsIgnoreCase("Bike")) {

            if (serviceType.equalsIgnoreCase("Oil Change"))
                serviceCost = 500;
            else if (serviceType.equalsIgnoreCase("Washing"))
                serviceCost = 100;
            else if (serviceType.equalsIgnoreCase("General Service"))
                serviceCost = 1000;
            else if (serviceType.equalsIgnoreCase("Brake Repair"))
                serviceCost = 500;

        } else if (vehicleType.equalsIgnoreCase("Scooter")) {

            if (serviceType.equalsIgnoreCase("Oil Change"))
                serviceCost = 400;
            else if (serviceType.equalsIgnoreCase("Washing"))
                serviceCost = 100;
            else if (serviceType.equalsIgnoreCase("General Service"))
                serviceCost = 800;
            else if (serviceType.equalsIgnoreCase("Brake Repair"))
                serviceCost = 400;

        } else if (vehicleType.equalsIgnoreCase("Truck")) {

            if (serviceType.equalsIgnoreCase("Oil Change"))
                serviceCost = 3500;
            else if (serviceType.equalsIgnoreCase("Washing"))
                serviceCost = 700;
            else if (serviceType.equalsIgnoreCase("General Service"))
                serviceCost = 6000;
            else if (serviceType.equalsIgnoreCase("Brake Repair"))
                serviceCost = 3000;

        } else if (vehicleType.equalsIgnoreCase("Bus")) {

            if (serviceType.equalsIgnoreCase("Oil Change"))
                serviceCost = 4000;
            else if (serviceType.equalsIgnoreCase("Washing"))
                serviceCost = 800;
            else if (serviceType.equalsIgnoreCase("General Service"))
                serviceCost = 7000;
            else if (serviceType.equalsIgnoreCase("Brake Repair"))
                serviceCost = 3500;

        } else if (vehicleType.equalsIgnoreCase("Auto Rickshaw")) {

            if (serviceType.equalsIgnoreCase("Oil Change"))
                serviceCost = 700;
            else if (serviceType.equalsIgnoreCase("Washing"))
                serviceCost = 150;
            else if (serviceType.equalsIgnoreCase("General Service"))
                serviceCost = 1500;
            else if (serviceType.equalsIgnoreCase("Brake Repair"))
                serviceCost = 700;
        }
    }

    public void displayService() {

        System.out.println("Service ID: " + serviceId);
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Service Type: " + serviceType);
        System.out.println("Service Status: " + serviceStatus);
        System.out.println("Service Cost: Rs. " + serviceCost);
    }
}
