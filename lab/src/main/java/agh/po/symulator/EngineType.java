package agh.po.symulator;

public enum EngineType {
    PETROL("Benzynowy 1.6", 6000, 120, 500, 6500),
    DIESEL("Diesel 2.0 TDI", 9500, 165, 500, 4500);

    private final String name;
    private final double price;
    private final double weight;
    private final int revolutionsStep;
    private final int revolutionsMax;

    EngineType(String name, double price, double weight, int revolutionsStep, int revolutionsMax) {
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.revolutionsStep = revolutionsStep;
        this.revolutionsMax = revolutionsMax;
    }

    public Engine create() {
        return new Engine("Standard", name, price, weight, revolutionsStep, revolutionsMax);
    }

    @Override
    public String toString() {
        return name;
    }
}