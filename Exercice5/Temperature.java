package Exercice5;

public class Temperature {
    private double value;

    public Temperature(double value) {
        setValue(value);
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        if (value < -273.15) {
            throw new IllegalArgumentException("Température est inferieur a -273,15 ");
        }
        this.value = value;
    }
}
