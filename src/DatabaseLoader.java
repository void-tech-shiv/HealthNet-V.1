import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseLoader {

    public static List<Patient> loadPatients() {
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            List<Patient> patientList = new ArrayList<>();
            String query = "SELECT * FROM Patients";

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {

                while (rs.next()) {
                    int patientId = rs.getInt("PatientID");
                    String name = rs.getString("Name");
                    int age = rs.getInt("Age");
                    String gender = rs.getString("Gender");
                    String disease = rs.getString("Disease");
                    String bloodGroup = rs.getString("BloodGroup");
                    String phone = rs.getString("Phone");
                    String address = rs.getString("Address");
                    String city = rs.getString("City");
                    String state = rs.getString("State");
                    String doctor = rs.getString("Doctor");
                    int heightCm = rs.getInt("Height_cm");
                    int weightKg = rs.getInt("Weight_kg");
                    String bloodPressure = rs.getString("BloodPressure");
                    int sugarLevelMgDl = rs.getInt("SugarLevel_mg_dL");
                    int heartRateBpm = rs.getInt("HeartRate_bpm");
                    String admissionDate = rs.getString("AdmissionDate");
                    String dischargeDate = rs.getString("DischargeDate");

                    Patient p = new Patient(patientId, name, age, gender, disease, bloodGroup, phone, address,
                            city, state, doctor, heightCm, weightKg, bloodPressure, sugarLevelMgDl, heartRateBpm,
                            admissionDate, dischargeDate);
                    patientList.add(p);
                }
                return patientList;
            } catch (SQLException e) {
                System.err.println("Error reading from database: " + e.getMessage());
            }
        }

        return loadPatientsFromCsv();
    }

    public static void savePatients(List<Patient> patients) {
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            String truncateQuery = "TRUNCATE TABLE Patients";
            String insertQuery = "INSERT INTO Patients (PatientID, Name, Age, Gender, Disease, BloodGroup, Phone, " +
                    "Address, City, State, Doctor, Height_cm, Weight_kg, BloodPressure, SugarLevel_mg_dL, " +
                    "HeartRate_bpm, AdmissionDate, DischargeDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try {
                conn.setAutoCommit(false);

                try (Statement stmt = conn.createStatement()) {
                    stmt.executeUpdate(truncateQuery);
                }

                try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                    for (Patient p : patients) {
                        pstmt.setInt(1, p.patientId);
                        pstmt.setString(2, p.name);
                        pstmt.setInt(3, p.age);
                        pstmt.setString(4, p.gender);
                        pstmt.setString(5, p.disease);
                        pstmt.setString(6, p.bloodGroup);
                        pstmt.setString(7, p.phone);
                        pstmt.setString(8, p.address);
                        pstmt.setString(9, p.city);
                        pstmt.setString(10, p.state);
                        pstmt.setString(11, p.doctor);
                        pstmt.setInt(12, p.heightCm);
                        pstmt.setInt(13, p.weightKg);
                        pstmt.setString(14, p.bloodPressure);
                        pstmt.setInt(15, p.sugarLevelMgDl);
                        pstmt.setInt(16, p.heartRateBpm);
                        pstmt.setString(17, p.admissionDate);
                        pstmt.setString(18, p.dischargeDate);
                        pstmt.addBatch();
                    }
                    pstmt.executeBatch();
                }

                conn.commit();
            } catch (SQLException e) {
                System.err.println("Error writing to database: " + e.getMessage());
            }
            return;
        }

        savePatientsToCsv(patients);
    }

    private static List<Patient> loadPatientsFromCsv() {
        List<Patient> patientList = new ArrayList<>();
        Path csvPath = Path.of("DataSet_HealthNet.csv");

        if (!Files.exists(csvPath)) {
            System.err.println("CSV data file not found: " + csvPath);
            return patientList;
        }

        try (BufferedReader reader = Files.newBufferedReader(csvPath)) {
            String line;
            boolean headerSkipped = false;
            while ((line = reader.readLine()) != null) {
                if (!headerSkipped) {
                    headerSkipped = true;
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length < 18) {
                    continue;
                }

                Patient patient = new Patient(
                        Integer.parseInt(parts[0].trim()),
                        parts[1].trim(),
                        Integer.parseInt(parts[2].trim()),
                        parts[3].trim(),
                        parts[4].trim(),
                        parts[5].trim(),
                        parts[6].trim(),
                        parts[7].trim(),
                        parts[8].trim(),
                        parts[9].trim(),
                        parts[10].trim(),
                        Integer.parseInt(parts[11].trim()),
                        Integer.parseInt(parts[12].trim()),
                        parts[13].trim(),
                        Integer.parseInt(parts[14].trim()),
                        Integer.parseInt(parts[15].trim()),
                        parts[16].trim(),
                        parts[17].trim()
                );
                patientList.add(patient);
            }
        } catch (IOException e) {
            System.err.println("Error reading CSV data: " + e.getMessage());
        }

        return patientList;
    }

    private static void savePatientsToCsv(List<Patient> patients) {
        Path csvPath = Path.of("DataSet_HealthNet.csv");
        try (BufferedWriter writer = Files.newBufferedWriter(csvPath)) {
            writer.write("PatientID,Name,Age,Gender,Disease,BloodGroup,Phone,Address,City,State,Doctor,Height_cm,Weight_kg,BloodPressure,SugarLevel_mg_dL,HeartRate_bpm,AdmissionDate,DischargeDate\n");
            for (Patient p : patients) {
                writer.write(String.format("%d,%s,%d,%s,%s,%s,%s,%s,%s,%s,%s,%d,%d,%s,%d,%d,%s,%s\n",
                        p.patientId, p.name, p.age, p.gender, p.disease, p.bloodGroup, p.phone, p.address, p.city,
                        p.state, p.doctor, p.heightCm, p.weightKg, p.bloodPressure, p.sugarLevelMgDl,
                        p.heartRateBpm, p.admissionDate, p.dischargeDate));
            }
        } catch (IOException e) {
            System.err.println("Error writing CSV data: " + e.getMessage());
        }
    }
}
