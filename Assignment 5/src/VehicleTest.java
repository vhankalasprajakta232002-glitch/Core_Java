class vehicle {
	String vehicleNumber;
	String model;
	String companyName;
	int noOfWheels;
	double price;

	vehicle() {

		this.vehicleNumber = "not given";
		this.model = "not given";
		this.companyName = "not given";
		this.noOfWheels = 0;
		this.price = 0.0;
	}

	vehicle(String vehicleNumber, String model, String companyName, int noOfWheels, double price) {

		this.vehicleNumber = vehicleNumber;
		this.model = model;
		this.companyName = companyName;
		this.noOfWheels = noOfWheels;
		this.price = price;
	}

	String getVehicleNumber() {
		return vehicleNumber;
	}

	void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	String getModel() {
		return model;
	}

	void setModel(String model) {
		this.model = model;
	}

	String getCompanyName() {
		return companyName;
	}

	void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	int getNoOfWheels() {
		return noOfWheels;
	}

	void setNoOfWheels(int noOfWheels) {
		this.noOfWheels = noOfWheels;
	}

	double getPrice() {
		return price;
	}

	void setPrice(double price) {
		this.price = price;
	}

	void display() {
		System.out.println("vehicle number is:" + vehicleNumber);
		System.out.println("model is:" + model);
		System.out.println("companyname is:" + companyName);
		System.out.println("no of wheels is:" + noOfWheels);
	}

}

//--------Bike extends class-------------------

class Bike extends vehicle {
	int noOfStands;
	int noOfHelmets;
	String bikeCategory;

	Bike() {
		super();
		this.noOfStands = 0;
		this.noOfHelmets = 0;
		this.bikeCategory = "not given";
	}

	Bike(String vehicleNumber, String model, String companyName, int noOfWheels, double price, int noOfStands,
			int noOfHelmets, String bikeCategory) {
		super(vehicleNumber, model, companyName, noOfWheels, price);
		this.noOfStands = noOfStands;
		this.noOfHelmets = noOfHelmets;
		this.bikeCategory = bikeCategory;
	}

	int getNoOfStands() {
		return noOfStands;
	}

	void setNoOfStands(int noOfStands) {
		this.noOfStands = noOfStands;
	}

	int getNoOfHelmets() {
		return noOfHelmets;
	}

	void setNoOfHelmets(int noOfHelmets) {
		this.noOfHelmets = noOfHelmets;
	}

	String getBikeCategory() {
		return bikeCategory;
	}

	void setBikeCategory(String bikeCategory) {
		this.bikeCategory = bikeCategory;
	}

	void displayBike() {
		super.display();
		System.out.println("Bike no of stands is:" + noOfStands);

		System.out.println("Bike no of helmets:" + noOfHelmets);
		System.out.println("Bike category is:" + bikeCategory);
	}

}

class Car extends vehicle {
	boolean hasPowerSteering;
	String driveMode;
	boolean parkingAssistSensors;

	Car() {
		super();
		this.hasPowerSteering = false;
		this.driveMode = "not given";
		this.parkingAssistSensors = false;
	}

	Car(String vehicleNumber, String model, String companyName, int noOfWheels, double price, boolean hasPowerSteering,
			String driveMode, boolean parkingAssistSensors) {
		
		super(vehicleNumber, model, companyName, noOfWheels, price);
		this.hasPowerSteering = hasPowerSteering;
		this.driveMode = driveMode;
		this.parkingAssistSensors = parkingAssistSensors;
	}

	boolean isHasPowerSteering() {
		return hasPowerSteering;
	}

	void setHasPowerSteering(boolean hasPowerSteering) {
		this.hasPowerSteering = hasPowerSteering;
	}

	String getDriveMode() {
		return driveMode;
	}

	void setDriveMode(String driveMode) {
		this.driveMode = driveMode;
	}

	boolean isParkingAssistSensors() {
		return parkingAssistSensors;
	}

	void setParkingAssistSensors(boolean parkingAssistSensors) {
		this.parkingAssistSensors = parkingAssistSensors;
	}

	void displayCar() {
		super.display();
		System.out.println("Car has power steering:" + hasPowerSteering);
		System.out.println("Car driving mode:" + driveMode);
		System.out.println("Car parking assistant sensors:" + parkingAssistSensors);

	}

}

class Bus extends vehicle {
	int passengerCapacity;
	int standingCapacity;

	Bus() {
		super();
		this.passengerCapacity = 0;
		this.standingCapacity = 0;
	}

	Bus(String vehicleNumber, String model, String companyName, int noOfWheels, double price, int passengerCapacity,
			int standingCapacity) {
		super(vehicleNumber, model, companyName, noOfWheels, price);

		this.passengerCapacity = passengerCapacity;
		this.standingCapacity = standingCapacity;
	}

	int getPassengerCapacity() {
		return passengerCapacity;
	}

	void setPassengerCapacity(int passengerCapacity) {
		this.passengerCapacity = passengerCapacity;
	}

	int getStandingCapacity() {
		return standingCapacity;
	}

	void setStandingCapacity(int standingCapacity) {
		this.standingCapacity = standingCapacity;
	}

	void displayBus() {
		super.display();
		System.out.println("Bus passenger capacity:" + passengerCapacity);
		System.out.println("Bus standing Capacity:" + standingCapacity);
	}

}

public class VehicleTest {

	public static void main(String[] args) {

		vehicle v = new vehicle("MH123", "Activa 6G", "Honda", 2, 85000);
		v.display();
		
		System.out.println();

		Bike b = new Bike("MH34", "Shine", "Honda", 2, 85000, 1, 2, "commuter");
		b.displayBike();

		System.out.println();

		Bus b1 = new Bus("MH23", "volvo", "Tata", 6, 85000, 40, 20);
		b1.displayBus();

		System.out.println();

		Car c = new Car("MH24", "City", "Honda", 4, 5000, true, "Sport", true);
		c.displayCar();

	}

}
