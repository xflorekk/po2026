package agh.po.symulator;

public abstract class Component {
    protected String producent;
    protected String model;
    protected double price;
    protected double weight;

    public Component() {}

    public Component(String producent, String model, double price, double weight) {
        this.producent = producent;
        this.model = model;
        this.price = price;
        this.weight = weight;
    }

    public String getProducent() { return producent; }
    public String getModel() { return model; }
    public double getPrice() { return price; }
    public double getWeight() { return weight; }
}