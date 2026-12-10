package agh.po.symulator;

public class Car {
    private String model;
    private String registrationNumber;
    private double weight;
    private Engine engine;
    private Transmission transmission;
    private Position position;

    public Car(String model, String registrationNumber, double weight, Engine e, Transmission t, Position p) {
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.weight = weight;
        this.engine = e;
        this.transmission = t;
        this.position = p;
    }

    public Car(Engine e, Transmission t, Position p) {
        this("Unknown", "KR 00000", 1200.0, e, t, p);
    }

    public void startCar() {
        engine.engineOn();
    }

    public void turnOffCar() {
        engine.engineOff();
    }

    public double getSpeed() {
        if (engine.getRevolutions() == 0 || transmission.getGear() == 0) {
            return 0.0;
        }
        // Przykładowe wyliczenie prędkości na podstawie obrotów i biegu
        return Math.abs(transmission.getGear()) * (engine.getRevolutions() / 100.0);
    }

    public String getModel() { return model; }
    public String getRegistrationNumber() { return registrationNumber; }
    public double getTotalWeight() {
        return weight + engine.getWeight() + transmission.getWeight() + transmission.getClutch().getWeight();
    }
    public Engine getEngine() { return engine; }
    public Transmission getTransmission() { return transmission; }
    public Position getPosition() { return position; }

    @Override
    public String toString() {
        return model + " (" + registrationNumber + ")";
    }
}