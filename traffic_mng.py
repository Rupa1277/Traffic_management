class Driver:
    def __init__(self, driver_id, name, license_number):
        self.driver_id = driver_id
        self.name = name
        self.license_number = license_number
        self.vehicles = []

    def add_vehicle(self, vehicle):
        self.vehicles.append(vehicle)


class Vehicle:
    def __init__(self, vehicle_id, license_plate, vehicle_type):
        self.vehicle_id = vehicle_id
        self.license_plate = license_plate
        self.type = vehicle_type
        self.driver = None
        self.road = None

    def assign_driver(self, driver):
        self.driver = driver

    def assign_road(self, road):
        self.road = road


class Road:
    def __init__(self, road_id, name, location):
        self.road_id = road_id
        self.name = name
        self.location = location
        self.vehicles = []
        self.police_list = []
        self.traffic_lights = []

    def add_vehicle(self, vehicle):
        self.vehicles.append(vehicle)

    def add_police(self, police):
        self.police_list.append(police)

    def add_light(self, light):
        self.traffic_lights.append(light)


class TrafficPolice:
    def __init__(self, police_id, name, badge_number):
        self.police_id = police_id
        self.name = name
        self.badge_number = badge_number
        self.assigned_road = None

    def assign_road(self, road):
        self.assigned_road = road


class TrafficLight:
    def __init__(self, light_id, status, road):
        self.light_id = light_id
        self.status = status
        self.road = road

    def change_status(self, new_status):
        self.status = new_status


# Main program
if __name__ == "__main__":
    driver = Driver(1, "Rupali", "DL123456")
    car = Vehicle(101, "KA01AB1234", "Car")

    car.assign_driver(driver)
    driver.add_vehicle(car)

    road = Road(201, "MG Road", "Bangalore")
    car.assign_road(road)
    road.add_vehicle(car)

    police = TrafficPolice(301, "Officer Bob", "BP999")
    police.assign_road(road)
    road.add_police(police)

    light = TrafficLight(401, "Red", road)
    road.add_light(light)
    light.change_status("Green")

    print("Traffic Control System Initialized Successfully.")
    print(f"Driver: {driver.name}, Vehicle: {car.license_plate}")
    print(f"Road: {road.name}, Location: {road.location}")
    print(f"Traffic Light Status: {light.status}")
    print(f"Traffic Police: {police.name}")
