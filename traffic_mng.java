package traffic_mng;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        Driver driver1 = new Driver(1, "Rupali", "DL446986");
        Vehicle car = new Vehicle(101, "GA03Bk7593", "Car");

        car.assignDriver(driver1);
        driver1.addVehicle(car);

        Road road1 = new Road(201, "Divja Circle", "Panjim");
        car.assignRoad(road1);
        road1.addVehicle(car);

        TrafficPolice police1 = new TrafficPolice(301, "Officer Divkar", "BP999");
        police1.assignRoad(road1);
        road1.addPolice(police1);

        TrafficLight light1 = new TrafficLight(401, "Red", road1);
        road1.addLight(light1);
        light1.changeStatus("Green");

        System.out.println("Traffic Control System Initialized Successfully!");
        System.out.println("Driver: " + driver1.getName() + ", Vehicle: " + car.getLicensePlate());
        System.out.println("Road: " + road1.getName() + ", City: " + road1.getLocation());
        System.out.println("Traffic Light Status: " + light1.getStatus());
        System.out.println("Traffic Police: " + police1.getName());
    }
}



class Road {
    private int roadId;
    private String name;
    private String location;

    private List<Vehicle> vehicles = new ArrayList<>();
    private List<TrafficPolice> policeList = new ArrayList<>();
    private List<TrafficLight> lights = new ArrayList<>();

    public Road(int roadId, String name, String location) {
        this.roadId = roadId;
        this.name = name;
        this.location = location;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void addPolice(TrafficPolice police) {
        policeList.add(police);
    }

    public void addLight(TrafficLight light) {
        lights.add(light);
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }
}

class Vehicle {
    private int vehicleId;
    private String licensePlate;
    private String type;
    private Driver driver;
    private Road road;

    public Vehicle(int vehicleId, String licensePlate, String type) {
        this.vehicleId = vehicleId;
        this.licensePlate = licensePlate;
        this.type = type;
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    public void assignRoad(Road road) {
        this.road = road;
    }

    public String getLicensePlate() {
        return licensePlate;
    }
}

class Driver {
    private int driverId;
    private String name;
    private String licenseNumber;
    private List<Vehicle> vehicles = new ArrayList<>();

    public Driver(int driverId, String name, String licenseNumber) {
        this.driverId = driverId;
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public String getName() {
        return name;
    }
}

class TrafficPolice {
    private int policeId;
    private String name;
    private String badgeNumber;
    private Road assignedRoad;

    public TrafficPolice(int policeId, String name, String badgeNumber) {
        this.policeId = policeId;
        this.name = name;
        this.badgeNumber = badgeNumber;
    }

    public void assignRoad(Road road) {
        this.assignedRoad = road;
    }

    public String getName() {
        return name;
    }
}

class TrafficLight {
    private int lightId;
    private String status;
    private Road road;

    public TrafficLight(int lightId, String status, Road road) {
        this.lightId = lightId;
        this.status = status;
        this.road = road;
    }

    public void changeStatus(String newStatus) {
        this.status = newStatus;
    }

    public String getStatus() {
        return status;
    }
}
