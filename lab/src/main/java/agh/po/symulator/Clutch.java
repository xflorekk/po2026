package agh.po.symulator;

public class Clutch extends Component {
    private Boolean clutchState;

    public Clutch() {
        this.clutchState = false;
    }

    public Clutch(String producent, String model, double price, double weight) {
        super(producent, model, price, weight);
        this.clutchState = false;
    }

    public void clutchPress() {
        clutchState = true;
    }

    public void clutchRelease() {
        clutchState = false;
    }

    public Boolean getClutchState() {
        return clutchState != null && clutchState;
    }
}