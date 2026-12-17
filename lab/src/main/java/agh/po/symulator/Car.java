package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Car extends Thread {
    private String model;
    private String registrationNumber;
    private double weight;
    private double maxSpeed;
    private Engine engine;
    private Transmission transmission;
    private Position position;

    private volatile Position target;
    private final List<CarListener> listeners = new ArrayList<>();

    public Car(String model, String registrationNumber, double weight, double maxSpeed, Engine e, Transmission t, Position p) {
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.weight = weight;
        this.maxSpeed = maxSpeed;
        this.engine = e;
        this.transmission = t;
        this.position = p;

        setDaemon(true);
        start();
    }

    public Car(String model, String registrationNumber, double weight, Engine e, Transmission t, Position p) {
        this(model, registrationNumber, weight, 180.0, e, t, p);
    }

    public Car(Engine e, Transmission t, Position p) {
        this("Unknown", "KR 00000", 1200.0, 180.0, e, t, p);
    }

    // --- Wzorzec Obserwator ---
    public void addListener(CarListener l) {
        if (l != null && !listeners.contains(l)) {
            listeners.add(l);
        }
    }

    public void removeListener(CarListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (CarListener l : new ArrayList<>(listeners)) {
            l.update();
        }
    }

    // --- Akcje zmieniające stan ---
    public void startCar() {
        engine.engineOn();
        notifyListeners();
    }

    public void turnOffCar() {
        engine.engineOff();
        notifyListeners();
    }

    public void gearUp() throws Exception {
        transmission.shiftUp();
        notifyListeners();
    }

    public void gearDown() throws Exception {
        transmission.shiftDown();
        notifyListeners();
    }

    public void throttleUp() {
        engine.revolutionsStepUp();
        notifyListeners();
    }

    public void throttleDown() {
        engine.revolutionsStepDown();
        notifyListeners();
    }

    public void pressClutch() {
        transmission.getClutch().clutchPress();
        notifyListeners();
    }

    public void releaseClutch() {
        transmission.getClutch().clutchRelease();
        notifyListeners();
    }

    // --- Jazda w wątku ---
    public void driveTo(Position newTarget) {
        this.target = newTarget;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Position destination = target;
            if (destination != null && !position.equalsPosition(destination)) {
                double speed = getSpeed();
                if (speed > 0) {
                    position.move(dt, speed, destination);
                    notifyListeners();
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public double getSpeed() {
        if (engine.getRevolutions() == 0 || transmission.getGear() == 0 || transmission.getClutch().getClutchState()) {
            return 0.0;
        }
        double calculatedSpeed = Math.abs(transmission.getGear()) * (engine.getRevolutions() / 100.0);
        return Math.min(calculatedSpeed, maxSpeed);
    }

    public double getMaxSpeed() {
        return maxSpeed;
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