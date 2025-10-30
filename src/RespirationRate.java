import java.util.Random;

public class RespirationRate extends Observation {

    public RespirationRate() {
        setRespirationValue(RespirationValue);
    }

    public void setRespirationValue(double value) {
        RespirationValue = value;
    }

    public double getRespirationValue() {
        return RespirationValue;
    }

    public String toString() {
        return String.format(" %f bpm", getRespirationValue()); // bpm, breath per minute
    }

    public boolean dangerousRespirationRate() {
        if ((getRespirationValue() > 18) && (getRespirationValue() < 12))
            return true; // https://www.cosinuss.com/en/measured-data/vital-signs/respiration-rate/ (source of info for value)
        else return false;
    }

    // Private Data
    private double RespirationValue = 15;

    // Satisfying abstract of observation class
    public String type() {
        return "Respiration Rate";
    }

    public String data() {
        return toString();
    }

    public boolean dangerous() {
        return dangerousRespirationRate();
    }

    public void sample(Random random) {
        setRespirationValue(10 + (10 * random.nextDouble()));
    }
}

