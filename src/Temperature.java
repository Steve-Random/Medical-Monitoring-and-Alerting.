import java.util.Random;

public class Temperature extends Observation {

    public enum Units {
        Celsius,
        Farenheit
    }

    public Temperature(double value, Units units) {
        if (units == Units.Celsius) {
            setCelsius(value);
        } else {
            setFarenheit(value);
        }
    }

    public void setCelsius(double value) {
        celsiusValue = value;
    }

    public void setFarenheit(double value) {
        celsiusValue = farenheitToCelsius(value);
    }

    public double getCelsius() {
        return celsiusValue;
    }

    public double getFarenheit() {
        return celsiusToFarenheit(celsiusValue);
    }

    public String toString() {
        return String.format("%.1f C %.1f F", getCelsius(), getFarenheit());
    }

    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (!(obj instanceof Temperature)) return false;
        Temperature temp = (Temperature) obj;
        return (Math.abs(temp.getCelsius() - getCelsius()) < 0.05);
    }

    // Returns true if this temperature represents a fever
    public boolean fever() {
        return (celsiusValue >= 37.8); // according to:
// https://www.mayoclinic.org/diseases-conditions/fever/symptoms-causes/syc-20352759
    }

    // Private data
    private double celsiusValue = 0;

    private double farenheitToCelsius(double fVal) {
        return ((fVal - 32.0) * 5.0) / 9.0;
    }

    private double celsiusToFarenheit(double cVal) {
        return ((cVal * 9.0) / 5.0 + 32.0);
    }

    // Satisfying abstract of observation class
    public String type() {
        return "Temperature";
    }

    public String data() {
        return toString();
    }

    public boolean dangerous() {
        return fever();
    }

    public void sample(Random random) {
        setCelsius(10 + (29 * random.nextDouble()));
    }

}

