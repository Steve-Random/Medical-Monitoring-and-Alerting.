import java.util.Random;

public class main {
    static Random rand = new Random();

    public static void main(String[] args) {
         Queue.UnitTest();
// Simulation data
        Patient[] patients = factory_P(rand);
        Nurse[] nurses = factory_N(rand, rand);
        Queue alert = new Queue();
        Queue alert_resolved = new Queue();
        int sum_alerts = 0;

// Simulation run
        for (int time = 0; time < 1440; time += 10) {
            sum_alerts += alert.length();
            for (int j = 0; j < nurses.length; j++) {
                nurses[j].solve_alerts(alert, alert_resolved, time);
            }
            for (int i = 0; i < patients.length; i++) {
                patients[i].Update_alert(alert, rand, time);
            }
        }
        System.out.println("The total number of alerts is: " + sum_alerts);

// Computing and outputting statistical data
        processing_statistics(alert, alert_resolved);
    }

// Simulation data build up
    public static Patient[] factory_P(Random rand) {
        Patient[] array = new Patient[150];
        for (int i = 0; i < array.length; i++) {
            array[i] = new Patient("Patient" + rand.nextInt(1, 50));
            array[i].addObservation(new Pulse());
            array[i].addObservation(new DiastolicBloodPressure());
//   array[i].addObservation( new Temperature());
            array[i].addObservation(new SystolicBloodPressure());
            array[i].addObservation(new RespirationRate());
        }
        return array;
    }

    public static Nurse[] factory_N(Random rand, Random rand2) {
        Nurse[] array = new Nurse[30];
        for (int i = 0; i < array.length; i++) {
            array[i] = new Nurse("Nurse" + rand.nextInt(1, 3));
        }
        return array;
    }

    public static void processing_statistics(Queue alert, Queue alert_resolved) {

        System.out.println("The total number of solved alerts is: " + alert_resolved.length());

        Alert item;
        int count = alert_resolved.length();
        int max = 0;
        int sum = 0;

        while ((item = alert_resolved.dequeue()) != null) {
            sum += item.Duration();
            if (max <= item.Duration()) {
                max = item.Duration();
            }
        }
        double average = (double) sum / count;

        System.out.println("The maximum time to resolve an alert is: " + max);
        System.out.println("The average time to resolve an alert is: " + average);
    }

}


// Some method on the internet....

//  public static String generating_random_string(){
//     byte [] array = new byte[8]; // Length of the string is bounded to 8
//     new Random().nextBytes(array);
//     String generatedString = new String (array);
//     return generatedString;/
//  }

