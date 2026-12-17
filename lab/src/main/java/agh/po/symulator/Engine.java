package agh.po.symulator;

public class Engine extends Component {
    private Integer revolutions;
    private Integer revolutionsStep;
    private Integer revolutionsMax;

    public Engine() {
        this.revolutions = 0;
        this.revolutionsStep = 500;
        this.revolutionsMax = 6000;
    }

    public Engine(String producent, String model, double price, double weight, int revolutionsStep, int revolutionsMax) {
        super(producent, model, price, weight);
        this.revolutions = 0;
        this.revolutionsStep = revolutionsStep;
        this.revolutionsMax = revolutionsMax;
    }

    public void revolutionsStepUp() {
        if (revolutions >= 1000 && revolutions < revolutionsMax) {
            revolutions = Math.min(revolutions + revolutionsStep, revolutionsMax);
        }
    }

    public void revolutionsStepDown() {
        if (revolutions > 1000) {
            revolutions = Math.max(revolutions - revolutionsStep, 1000);
        }
    }

    public void engineOn() {
        revolutions = 1000;
    }

    public void engineOff() {
        revolutions = 0;
    }

    public Integer getRevolutions() {
        return revolutions;
    }

    public Integer getRevolutionsMax() {
        return revolutionsMax;
    }
}