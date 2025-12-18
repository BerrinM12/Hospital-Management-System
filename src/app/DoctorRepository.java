package app;

import java.sql.*;
import java.util.ArrayList;

public class DoctorRepository {
   
    private Connection conn;
    
    public DoctorRepository(Connect query){
        conn = query.getConnection();
    }
    
    public ArrayList<Doctor> loadDoctor(String filter) throws SQLException{
        if(conn==null){
            throw new SQLException("няма връзка с базата");
        }
        ArrayList<Doctor> doctors = new ArrayList();
        String sql = "select docID, name, specialty, phone from Doctor";
        if(filter.length()>0){
            sql += " where " + filter;
        }
        try(Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql))
        {
            while(rs.next()){
                Doctor d = new Doctor(
                    rs.getInt("docID"), rs.getString("name"),
                    rs.getString("specialty"), rs.getInt("phone")
                );
                doctors.add(d);
            }
        }
        
        return doctors;
    }
    
    // ъпдейт
    public boolean update(Doctor doctor) throws SQLException{
        if(conn==null){
            throw new SQLException("няма връзка с базата");
        }
        int rows = 0;
        String sql="UPDATE Doctor SET name=?, specialty=?,"
            + "phone=? where docID = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, doctor.getName());
            stmt.setString(2, doctor.getSpecialty());
            stmt.setInt(3, doctor.getPhone());
            stmt.setInt(4, doctor.getDocID());
            rows = stmt.executeUpdate();
            System.out.println("Rows affected: "+ rows);
        }
        return rows > 0;
    }
    
    // адд
    public Doctor add(Doctor doctor) throws SQLException {
        if(conn == null) {
            throw new SQLException("няма връзка с базата");
        }
        
        String sql = "INSERT INTO Doctor (name, specialty, phone) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, doctor.getName());
            stmt.setString(2, doctor.getSpecialty());
            stmt.setInt(3, doctor.getPhone());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        doctor.setID(generatedKeys.getInt(1));
                        return doctor;
                    }
                }
            }
        }
        return null;
    }

    // дизтриване
    public boolean delete(int docID) throws SQLException {
        if(conn == null) {
            throw new SQLException("няма връзка с базата");
        }
        String sql = "DELETE FROM Doctor WHERE docID = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, docID);
            int rows = stmt.executeUpdate();
            return rows > 0;
        }
    }
}