package service;

import java.sql.*;
import java.util.Scanner;
import db.DBConnection;

public class HospitalService {
    Scanner sc = new Scanner(System.in);

    // ======================= INPUT VALIDATION =======================

    private int getValidIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int val = sc.nextInt();
                sc.nextLine();
                return val;
            } else {
                System.out.println("Invalid input! Please enter a number only.");
                sc.nextLine();
            }
        }
    }

    private String getValidStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty() && input.matches("[a-zA-Z ]+")) {
                return input;
            } else {
                System.out.println("Invalid input! Please enter letters only.");
            }
        }
    }

    // ======================= PATIENT METHODS =======================

    public void addPatient() {
        int id = getValidIntInput("Enter Patient ID: ");
        String name = getValidStringInput("Enter Patient Name: ");
        int age = getValidIntInput("Enter Age: ");
        String disease = getValidStringInput("Enter Disease: ");

        String sql = "INSERT INTO patients (id, name, age, disease) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, disease);
            ps.executeUpdate();
            System.out.println("✅ Patient added successfully.");
        } catch (SQLException e) {
            System.out.println("❌ Error adding patient: " + e.getMessage());
        }
    }

    public void viewPatients() {
        String sql = "SELECT * FROM patients";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n=== Patient List ===");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("ID: %d | Name: %s | Age: %d | Disease: %s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("disease"));
            }
            if (!found) System.out.println("No patients found.");
        } catch (SQLException e) {
            System.out.println("❌ Error viewing patients: " + e.getMessage());
        }
    }

    public void deletePatient() {
        int id = getValidIntInput("Enter Patient ID to delete: ");
        String sql = "DELETE FROM patients WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Patient deleted successfully.");
            else System.out.println("⚠️ Patient ID not found.");
        } catch (SQLException e) {
            System.out.println("❌ Error deleting patient: " + e.getMessage());
        }
    }

    // ======================= DOCTOR METHODS =======================

    public void addDoctor() {
        int id = getValidIntInput("Enter Doctor ID: ");
        String name = getValidStringInput("Enter Doctor Name: ");
        String specialization = getValidStringInput("Enter Specialization: ");

        String sql = "INSERT INTO doctors (id, name, specialization) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, specialization);
            ps.executeUpdate();
            System.out.println("✅ Doctor added successfully.");
        } catch (SQLException e) {
            System.out.println("❌ Error adding doctor: " + e.getMessage());
        }
    }

    public void viewDoctors() {
        String sql = "SELECT * FROM doctors";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n=== Doctor List ===");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("ID: %d | Name: %s | Specialization: %s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getString("specialization"));
            }
            if (!found) System.out.println("No doctors found.");
        } catch (SQLException e) {
            System.out.println("❌ Error viewing doctors: " + e.getMessage());
        }
    }

    public void deleteDoctor() {
        int id = getValidIntInput("Enter Doctor ID to delete: ");
        String sql = "DELETE FROM doctors WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Doctor deleted successfully.");
            else System.out.println("⚠️ Doctor ID not found.");
        } catch (SQLException e) {
            System.out.println("❌ Error deleting doctor: " + e.getMessage());
        }
    }

    // ======================= NURSE METHODS =======================

    public void addNurse() {
        int id = getValidIntInput("Enter Nurse ID: ");
        String name = getValidStringInput("Enter Nurse Name: ");
        String department = getValidStringInput("Enter Department: ");

        String sql = "INSERT INTO nurses (id, name, department) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, department);
            ps.executeUpdate();
            System.out.println("✅ Nurse added successfully.");
        } catch (SQLException e) {
            System.out.println("❌ Error adding nurse: " + e.getMessage());
        }
    }

    public void viewNurses() {
        String sql = "SELECT * FROM nurses";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n=== Nurse List ===");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("ID: %d | Name: %s | Department: %s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getString("department"));
            }
            if (!found) System.out.println("No nurses found.");
        } catch (SQLException e) {
            System.out.println("❌ Error viewing nurses: " + e.getMessage());
        }
    }

    public void deleteNurse() {
        int id = getValidIntInput("Enter Nurse ID to delete: ");
        String sql = "DELETE FROM nurses WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Nurse deleted successfully.");
            else System.out.println("⚠️ Nurse ID not found.");
        } catch (SQLException e) {
            System.out.println("❌ Error deleting nurse: " + e.getMessage());
        }
    }

    // ======================= APPOINTMENT METHODS =======================

    public void addAppointment() {
        int patientId = getValidIntInput("Enter Patient ID: ");
        int doctorId = getValidIntInput("Enter Doctor ID: ");

        // Validate foreign keys first
        if (!recordExists("patients", patientId) || !recordExists("doctors", doctorId)) {
            System.out.println("⚠️ Invalid Patient or Doctor ID. Please try again.");
            return;
        }

        int date = getValidIntInput("Enter Appointment Date (YYYYMMDD): ");
        int time = getValidIntInput("Enter Appointment Time (e.g., 930 for 9:30): ");

        String sql = "INSERT INTO appointments (patient_id, doctor_id, date, time) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setInt(3, date);
            ps.setInt(4, time);
            ps.executeUpdate();
            System.out.println("✅ Appointment booked successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Error booking appointment: " + e.getMessage());
        }
    }

    private boolean recordExists(String table, int id) {
        String sql = "SELECT id FROM " + table + " WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            return false;
        }
    }

    public void viewAppointmentsByDoctor(int doctorId) {
        int date = getValidIntInput("Enter date to view appointments (YYYYMMDD): ");
        String sql = """
            SELECT a.id, p.name AS patient_name, a.time
            FROM appointments a
            JOIN patients p ON a.patient_id = p.id
            WHERE a.doctor_id = ? AND a.date = ?
            ORDER BY a.time
            """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, doctorId);
            ps.setInt(2, date);
            ResultSet rs = ps.executeQuery();
            System.out.println("\nAppointments on " + date + ":");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("Appointment ID: %d | Patient: %s | Time: %d%n",
                        rs.getInt("id"), rs.getString("patient_name"), rs.getInt("time"));
            }
            if (!found) System.out.println("No appointments for this date.");
        } catch (SQLException e) {
            System.out.println("❌ Error retrieving appointments: " + e.getMessage());
        }
    }

    // ======================= MODULE MENUS =======================

    public void patientMenu(Scanner sc, int patientId) {
        if (!recordExists("patients", patientId)) {
            System.out.println("⚠️ Invalid Patient ID.");
            return;
        }
        System.out.println("\nWelcome, Patient!");
        int choice;
        do {
            System.out.println("\n--- Patient Menu ---");
            System.out.println("1. Book Appointment");
            System.out.println("2. View Doctors");
            System.out.println("0. Logout");
            choice = getValidIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addAppointment();
                case 2 -> viewDoctors();
                case 0 -> System.out.println("Logging out...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    public void doctorMenu(Scanner sc, int doctorId) {
        if (!recordExists("doctors", doctorId)) {
            System.out.println("⚠️ Invalid Doctor ID.");
            return;
        }
        System.out.println("\nWelcome, Doctor!");
        int choice;
        do {
            System.out.println("\n--- Doctor Menu ---");
            System.out.println("1. View Appointments by Date");
            System.out.println("0. Logout");
            choice = getValidIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> viewAppointmentsByDoctor(doctorId);
                case 0 -> System.out.println("Logging out...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    public void nurseMenu(Scanner sc, int nurseId) {
        if (!recordExists("nurses", nurseId)) {
            System.out.println("⚠️ Invalid Nurse ID.");
            return;
        }
        System.out.println("\nWelcome, Nurse!");
        System.out.println("You can assist doctors and monitor appointments.");
    }
}

