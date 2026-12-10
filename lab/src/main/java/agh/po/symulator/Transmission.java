package agh.po.symulator;

public class Transmission extends Component {
    private Integer gear;
    private Integer gearNumber;
    private Clutch clutch;

    public Transmission() {
        this.gear = 0;
        this.gearNumber = 5;
        this.clutch = new Clutch();
    }

    public Transmission(String producent, String model, double price, double weight, int gearNumber, Clutch clutch) {
        super(producent, model, price, weight);
        this.gear = 0;
        this.gearNumber = gearNumber;
        this.clutch = clutch;
    }

    public void shiftUp() throws Exception {
        if (!clutch.getClutchState()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (gear < gearNumber) {
            gear++;
        }
    }

    public void shiftDown() throws Exception {
        if (!clutch.getClutchState()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (gear > -1) {
            gear--;
        }
    }

    public Integer getGear() { return gear; }
    public Clutch getClutch() { return clutch; }
}