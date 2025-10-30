import java.util.Random;

public class DiastolicBloodPressure extends Observation {

    public DiastolicBloodPressure() {
        setDPressureValue(DPressureValue);
    }

    public void setDPressureValue(double value) {
        DPressureValue = value;
    }

    public double getDPressureValue() {
        return DPressureValue;
    }

    public String toString() {
        return String.format(" %f mmHg", getDPressureValue());
    }

    public boolean dangerousDPressure() {
        if (getDPressureValue() > 80)
            return true; //https://www.ncbi.nlm.nih.gov/books/NBK279251/ (source of info for value)
        else return false;
    }

    // Private Data
    private double DPressureValue = 50;

    // Satisfying abstract of observation class
    public String type() {
        return "DiastolicBloodPressure";
    }

    public String data() {
        return toString();
    }

    public boolean dangerous() {
        return dangerousDPressure();
    }

    public void sample(Random random) {
        setDPressureValue(20 + (100 * random.nextDouble()));
    }

}

