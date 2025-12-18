package app;

import java.sql.*;
import java.util.ArrayList;

public class PatientRepository {

    private Connection conn;

    public PatientRepository(Connect query) {
        conn = query.getConnection();
    }

    public ArrayList<Patient> loadPatient(String filter) throws SQLException {
        if (conn == null) {
            throw new SQLException("няма връзка с базата");
        }
        
        ArrayList<Patient> list = new ArrayList();
        String sql = "select patientID, name, age, symptoms, phone, gender, docID from Patient";
        if (filter.length() > 0) {
            sql += " where " + filter;
        }
        
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("patientID"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("symptoms"), rs.getInt("phone"),
                        rs.getString("gender"), rs.getInt("docID")
                );
                list.add(p);
            }
        }

        return list;
    }
    
    // динамичен масив за филтър
    public ArrayList<Patient> loadPatientFilter(String filter) throws SQLException {
        if (conn == null) {
            throw new SQLException("Няма връзка с базата.");
        }
        
        ArrayList<Patient> list = new ArrayList<>();
        String sql = "SELECT patientID, name, age, symptoms, phone, gender, docID FROM Patient";
        
        boolean isFiltered = filter != null && !filter.isEmpty();
        
        if (isFiltered) {
            sql += " WHERE gender = ?";
        }
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            if (isFiltered) {
                stmt.setString(1, filter); 
            }
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Patient p = new Patient(
                            rs.getInt("patientID"), rs.getString("name"),
                            rs.getInt("age"), rs.getString("symptoms"), 
                            rs.getInt("phone"), rs.getString("gender"), 
                            rs.getInt("docID")
                    );
                    list.add(p);
                }
            }
        }
        
        return list;
    }

    // ъпдейт
    public Patient update(Patient patient) throws SQLException {
        if (conn == null) {
            throw new SQLException("няма връзка с базата");
        }
        int rows = 0;
        String sql = "UPDATE Patient SET name=?, age=?, symptoms=?, phone=?, gender=?, docID=? where patientID = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, patient.getName());
            stmt.setInt(2, patient.getAge());
            stmt.setString(3, patient.getSymptoms());
            stmt.setInt(4, patient.getPhone());
            stmt.setString(5, patient.getGender());
            stmt.setInt(6, patient.getDocID());
            stmt.setInt(7, patient.getPatientID());

            rows = stmt.executeUpdate();
            System.out.println("Rows affected: " + rows);
        }

        if (rows > 0) {
            return patient;
        } else {
            return null;
        }
    }

    // АДД 
    public Patient add(Patient patient) throws SQLException {
        if (conn == null) {
            throw new SQLException("няма връзка с базата");
        }

        String sql = "INSERT INTO Patient (name, age, symptoms, phone, gender, docID) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, patient.getName());
            stmt.setInt(2, patient.getAge());
            stmt.setString(3, patient.getSymptoms());
            stmt.setInt(4, patient.getPhone());
            stmt.setString(5, patient.getGender());
            stmt.setInt(6, patient.getDocID());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        patient.setPatientID(generatedKeys.getInt(1));
                        return patient;
                    }
                }
            }
        }
        return null;
    }

    // DELETE
    public boolean delete(int patientID) throws SQLException {
        if (conn == null) {
            throw new SQLException("няма връзка с базата");
        }
        String sql = "DELETE FROM Patient WHERE patientID = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, patientID);
            int rows = stmt.executeUpdate();
            return rows > 0;
        }
    }

}
