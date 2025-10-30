import java.util.Random;

public class SystolicBloodPressure extends Observation {

    public SystolicBloodPressure() {
        setSPressureValue(SPressureValue);
    }

    public void setSPressureValue(double value) {
        SPressureValue = value;
    }

    public double getSPressureValue() {
        return SPressureValue;
    }

    public String toString() {
        return String.format(" %f mmHg", getSPressureValue());
    }

    public boolean dangerousSPressure() {
        return (getSPressureValue() > 120);
            //https://www.ncbi.nlm.nih.gov/books/NBK279251/ (source of info for value)
    }

    // Private Data
    private double SPressureValue = 100;

    // satisfying abstract of observation class
    public String type() {
        return "SystolicBloodPressure";
    }

    public String data() {
        return toString();
    }

    public boolean dangerous() {
        return dangerousSPressure();
    }

    public void sample(Random random) {
        setSPressureValue(100 + (35 * random.nextDouble()));
    }

}
