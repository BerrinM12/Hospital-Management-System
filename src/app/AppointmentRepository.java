package app;

import java.sql.*;
import java.util.ArrayList;

public class AppointmentRepository {
    private Connection conn;
    

    public AppointmentRepository(Connect query){
        conn = query.getConnection();
    }
    
    public ArrayList<Appointment> loadAppointment(String filter) throws SQLException{
        if(conn==null){
            throw new SQLException("няма връзка с базата");
        }
        
        ArrayList<Appointment> list = new ArrayList();
        String sql = "select appointmentID, docID, patientID, date, time from Appointment";
        if(filter.length()>0){
            sql += " where " + filter;
        }
        try(Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql))
        {
            while(rs.next()){
                Appointment a = new Appointment(
                    rs.getInt("appointmentID"), rs.getInt("docID"),
                    rs.getInt("patientID"), rs.getString("date"),
                    rs.getString("time")
                );
                list.add(a);
            }
        }
        return list;
    }
    
    public Appointment add(Appointment appointment) throws SQLException {
        if (conn == null) {
            throw new SQLException("няма връзка с базата");
        }
        
        String sql = "INSERT INTO Appointment (docID, patientID, date, time) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, appointment.getDocID());
            stmt.setInt(2, appointment.getPatientID());
            stmt.setString(3, appointment.getDate());
            stmt.setString(4, appointment.getTime());

            int rows = stmt.executeUpdate();
            
            if (rows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        appointment.setAppointmentID(generatedKeys.getInt(1));
                    }
                }
                return appointment;
            }
        }
        return null;
    }
    
    public Appointment update(Appointment appointment) throws SQLException {
        if(conn==null){
            throw new SQLException("няма връзка с базата");
        }
        
        int rows = 0;
        
        String sql="UPDATE Appointment SET docID=?, patientID=?, date=?, time=? where appointmentID = ?"; 
        try(PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setInt(1, appointment.getDocID());
            stmt.setInt(2, appointment.getPatientID());
            stmt.setString(3, appointment.getDate());
            stmt.setString(4, appointment.getTime());
            stmt.setInt(5, appointment.getAppointmentID()); 
            
            rows = stmt.executeUpdate();
            System.out.println("Rows affected: "+ rows);
        }
        
        return (rows > 0) ? appointment : null; 
    }
    
    public boolean delete(int appointmentID) throws SQLException {
        if (conn == null) {
            throw new SQLException("няма връзка с базата");
        }
        int rows = 0;
        String sql = "DELETE FROM Appointment WHERE appointmentID = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, appointmentID);
            rows = stmt.executeUpdate();
        }
        return rows > 0;
    }
    
}