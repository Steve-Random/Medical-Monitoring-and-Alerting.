public class Alert {

    String PATIENTIDENTIFIER;
    String task;
    public int Start_time, End_time;

    public Alert(String StrId, String tk, int Sti) {
        PATIENTIDENTIFIER = StrId;
        task = tk;
        Start_time = Sti;
    }

    public String toString() {
        return String.format(PATIENTIDENTIFIER + " this is an alert:" + task);
    }

    public int Duration (){
       return  End_time - Start_time;
    }



}

