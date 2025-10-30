import java.util.Random;

public class Nurse {
    Random rand = new Random();
    public String NurseID;
    Alert current_alert;
    double Resolution_Probability = 0.8;

    public Nurse(String StrID) {
        NurseID = StrID;
        Alert current_alert = null;
    }

    public void solve_alerts (Queue alert, Queue alert_resolved, int end_time) {
        boolean resolved;

        if (current_alert == null) {
            current_alert = alert.dequeue();
        }
        while (current_alert != null) {
            resolved = !(rand.nextDouble() > Resolution_Probability);

            if (!resolved) {
                break;
            } else {
                current_alert.End_time = end_time;
                alert_resolved.enqueue(current_alert);
                current_alert = alert.dequeue();
            }
        }

    }

}
