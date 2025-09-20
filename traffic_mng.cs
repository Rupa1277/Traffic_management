using System;
using System.Collections.Generic;

class Driver {
    public int DriverId;
    public string Name;
    public string LicenseNumber;
    public List<Vehicle> Vehicles = new List<Vehicle>();

    public Driver(int id, string name, string license) {
        DriverId = id;
        Name = name;
        LicenseNumber = license;
    }

    public void AddVehicle(Vehicle vehicle) {
        Vehicles.Add(vehicle);
    }
}

class Vehicle {
    public int VehicleId;
    public string LicensePlate;
    public string Type;
    public Driver Driver;
    public Road Road;

    public Vehicle(int id, string plate, string type) {
        VehicleId = id;
        LicensePlate = plate;
        Type = type;
    }

    public void AssignDriver(Driver driver) {
        Driver = driver;
    }

    public void AssignRoad(Road road) {
        Road = road;
    }
}

class TrafficPolice {
    public int PoliceId;
    public string Name;
    public string BadgeNumber;
    public Road AssignedRoad;

    public TrafficPolice(int id, string name, string badge) {
        PoliceId = id;
        Name = name;
        BadgeNumber = badge;
    }

    public void AssignRoad(Road road) {
        AssignedRoad = road;
    }
}

class TrafficLight {
    public int LightId;
    public string Status;
    public Road Road;

    public TrafficLight(int id, string status, Road road) {
        LightId = id;
        Status = status;
        Road = road;
    }

    public void ChangeStatus(string newStatus) {
        Status = newStatus;
    }
}

class Road {
    public int RoadId;
    public string Name;
    public string Location;
    public List<Vehicle> Vehicles = new List<Vehicle>();
    public List<TrafficPolice> PoliceList = new List<TrafficPolice>();
    public List<TrafficLight> Lights = new List<TrafficLight>();

    public Road(int id, string name, string location) {
        RoadId = id;
        Name = name;
        Location = location;
    }

    public void AddVehicle(Vehicle vehicle) {
        Vehicles.Add(vehicle);
    }

    public void AddPolice(TrafficPolice police) {
        PoliceList.Add(police);
    }

    public void AddLight(TrafficLight light) {
        Lights.Add(light);
    }
}

class Program {
    static void Main() {
        Driver driver = new Driver(1, "Rupali", "DL123456");
        Vehicle car = new Vehicle(101, "KA01AB1234", "Car");
        car.AssignDriver(driver);
        driver.AddVehicle(car);

        Road road = new Road(201, "MG Road", "Bangalore");
        car.AssignRoad(road);
        road.AddVehicle(car);

        TrafficPolice police = new Traffic
