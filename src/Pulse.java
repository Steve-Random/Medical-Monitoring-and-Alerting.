import java.util.Random;

public class Pulse extends Observation {

    public Pulse() {
        setPulseValue(PulseValue);
    }

    public void setPulseValue(double value) {
        PulseValue = value;
    }

    public double getPulseValue() {
        return PulseValue;
    }

    public String toString() {
        return String.format(" %f bpm", getPulseValue()); // bpm, beats per minute
    }

    public boolean dangerousPulse() {
        if ((getPulseValue() > 100) || (getPulseValue() < 60))
            return true; //https://www.mayoclinic.org/healthy-lifestyle/fitness/expert-answers/heart-rate/faq-20057979 (source of info for value)
        else return false;
    }

    // Private Data
    private double PulseValue = 80;

    // Satisfying abstract of observation class
    public String type() {
        return "Pulse";
    }

    public String data() {
        return toString();
    }

    public boolean dangerous() {
        return dangerousPulse();
    }

    public void sample(Random random) {
        setPulseValue(55 + (40 * random.nextDouble()));
    }

}
