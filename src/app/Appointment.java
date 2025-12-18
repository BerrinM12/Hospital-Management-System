package app;

public class Appointment {

    private int appointmentID;
    private int docID;
    private int patientID;
    private String date;
    private String time;

    public Appointment() {

    }

    public Appointment(int appointmentID, int docID, int patientID, String date, String time) {
        this.appointmentID = appointmentID;
        this.docID = docID;
        this.patientID = patientID;
        this.date = date;
        this.time = time;
    }
    
    public void setAppointmentID(int appointmentID){ this.appointmentID = appointmentID; }
    public int getAppointmentID() { return appointmentID; }
    public void setID(int docID){ this.docID = docID; }
    public int getDocID() { return docID; }
    public void setPatientID(int patientID){ this.patientID = patientID; }
    public int getPatientID() { return patientID; }
    public void setDate(String date){ this.date = date; }
    public String getDate() { return date; }
    public void setTime (String time) { this.time = time; }
    public String getTime() { return time; }
    
    public Object[] toArray(){
        return new Object[]{
            appointmentID, docID, patientID,
            date, time
        };
    }
}
