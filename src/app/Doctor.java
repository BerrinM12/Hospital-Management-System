package app;

public class Doctor {
    private int docID;
    private String name;
    private String specialty;
    private int phone;
    
    public Doctor() {
        
    }
    
    public Doctor(int docID, String name, String specialty, int phone){
        this.docID = docID;
        this.name = name;
        this.specialty = specialty;
        this.phone = phone;
    }
    
    public void setID(int docID){ this.docID = docID; }
    public int getDocID() { return docID; }
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    public void setSpecialty (String specialty) { this.specialty = specialty; }
    public String getSpecialty() { return specialty; }
    public void setPhone(int phone) { this.phone = phone; }
    public int getPhone() { return phone; }

    public Object[] toArray(){
        return new Object[]{
            docID, name, specialty,
            phone
        };
    }
    
    
    
}

