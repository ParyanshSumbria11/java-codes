class Vehicle {
    protected String model;
    protected double baseRate;

    public Vehicle(String model, double baseRate) {
        this.model = model;
        this.baseRate = baseRate;
    }

    public double calculateRent(int days) {
        return baseRate * days;
    }

    public String getModel() {
        return model;
    }
}

class Car extends Vehicle {
    private double insuranceFee;

    public Car(String model, double baseRate, double insuranceFee) {
        super(model, baseRate);
        this.insuranceFee = insuranceFee;
    }

    @Override
    public double calculateRent(int days) {
        return super.calculateRent(days) + (insuranceFee * days);
    }
}

class LuxuryCar extends Car {
    private double chauffeurCharge;

    public LuxuryCar(String model, double baseRate, double insuranceFee, double chauffeurCharge) {
        super(model, baseRate, insuranceFee);
        this.chauffeurCharge = chauffeurCharge;
    }

    @Override
    public double calculateRent(int days) {
        return super.calculateRent(days) + (chauffeurCharge * days);
    }
}

public class CS3P3 {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("Generic Van", 1000.0),
            new Car("Sedan", 2000.0, 300.0),
            new LuxuryCar("Mercedes S-Class", 5000.0, 800.0, 1500.0)
        };

        int days = 3;
        for (Vehicle v : vehicles) {
            System.out.println(v.getModel() + " rent for " + days + " days: " + v.calculateRent(days));
        }
    }
}
