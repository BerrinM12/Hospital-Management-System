package app;

public class Patient {

    private int patientID;
    private String name;
    private int age;
    private String symptoms;
    private int phone;
    private String gender;
    private int docID;

    public Patient() {

    }
    
    public Patient(int patientID, String name, int age, String symptoms, int phone, String gender, int docID) {
        this.patientID = patientID;
        this.name = name;
        this.age = age;
        this.symptoms = symptoms;
        this.phone = phone;
        this.gender = gender;
        this.docID = docID;
    }

    public void setPatientID (int patientID) { this.patientID = patientID; }
    public int getPatientID() { return patientID; }
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    public void setAge(int age) { this.age = age; }
    public int getAge() { return age; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }
    public String getSymptoms() { return symptoms; }
    public void setPhone(int phone) { this.phone = phone; }
    public int getPhone() { return phone; }
    public void setGender(String gender) { this.gender = gender; }
    public String getGender() { return gender; }
    public void setDocID(int docID) { this.docID = docID; }
    public int getDocID() { return docID; }
    
    public Object[] toArray(){
        return new Object[]{
            patientID, name, age,
            symptoms, phone, gender, docID
        };
    }

}
