package module;

public class Appointment {
    private int id;
    private int patientId;
    private int doctorId;
    private int date;  
    private int time; 

    public Appointment() {}

    public Appointment(int id, int patientId, int doctorId, int date, int time) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getPatientId() {
        return patientId;
    }
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }
    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public int getDate() {
        return date;
    }
    public void setDate(int date) {
        this.date = date;
    }

    public int getTime() {
        return time;
    }
    public void setTime(int time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "Appointment ID: " + id + ", Patient ID: " + patientId +
                ", Doctor ID: " + doctorId + ", Date: " + date + ", Time: " + time;
    }
}
