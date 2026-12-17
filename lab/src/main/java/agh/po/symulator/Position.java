package agh.po.symulator;

public class Position {
    private double x;
    private double y;

    public Position(double c_x, double c_y) {
        x = c_x;
        y = c_y;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Position getPosition() {
        System.out.print("Position of car: " + x + ", " + y + " (x,y).");
        return this;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public boolean equalsPosition(Position other) {
        if (other == null) return false;
        return Math.abs(this.x - other.x) < 1e-2 && Math.abs(this.y - other.y) < 1e-2;
    }

    public void move(double dt, double v, Position target) {
        if (target == null || v <= 0) return;

        double dx = target.x - x;
        double dy = target.y - y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance < 1e-2) {
            x = target.x;
            y = target.y;
            return;
        }

        // Przesunięcie (v w jednostkach na sekundę, aby ruch na mapie był płynny i widoczny)
        double step = v * dt;

        // Zabezpieczenie przed przeskoczeniem celu
        if (step >= distance) {
            x = target.x;
            y = target.y;
        } else {
            x += step * dx / distance;
            y += step * dy / distance;
        }
    }
}