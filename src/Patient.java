import java.util.Random;

public class Patient {
    private String PATIENTIDETIFIER;

    public Patient(String patient_identifier) {
        PATIENTIDETIFIER = patient_identifier;
    }

    final int TOTAL_N_OF_OBS = 5;

    private Observation[] Observations = new Observation[TOTAL_N_OF_OBS];

    public String getIdentifier() {
        return PATIENTIDETIFIER;
    }

    //  public  Observation[] getObservationList() {return Observation;}

    public void addObservation(Observation additionalObs) {
        for (int i = 0; i < Observations.length; i++) {
            if (Observations[i] == null) {
                Observations[i] = additionalObs;
                break;
            }
        }
    }

    public String toString() {
        return String.format(getIdentifier());
    }

    public void Update_alert(Queue alert, Random rand,int Start_time) {
        for (int i = 0; i < Observations.length; i++) {
            if (Observations[i] != null) {
                Observations[i].sample(rand);
                if (Observations[i].dangerous()) {
                    alert.enqueue(new Alert(getIdentifier(), Observations[i] + " has an issue", Start_time));
                }
            }

        }
    }
}

