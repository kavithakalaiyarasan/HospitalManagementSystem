 package main;

import service.HospitalService;
import java.util.Scanner;

public class HospitalManagementMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalService hospitalService = new HospitalService();

        int mainChoice;

        do {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1. Admin");
            System.out.println("2. Doctor");
            System.out.println("3. Patient");
            System.out.println("4. Nurse");
            System.out.println("0. Exit");
            System.out.print("Enter your choice (0-4): ");

            while (!sc.hasNextInt()) {
                System.out.println("Input should be a number between 0 and 4. Please follow the instructions.");
                System.out.print("Enter your choice (0-4): ");
                sc.next();
            }

            mainChoice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (mainChoice) {
                case 1 -> adminMenu(sc, hospitalService);
                case 2 -> validateAndOpenDoctorMenu(sc, hospitalService);
                case 3 -> validateAndOpenPatientMenu(sc, hospitalService);
                case 4 -> validateAndOpenNurseMenu(sc, hospitalService);
                case 0 -> System.out.println("Thank you for using the Hospital Management System.");
                default -> System.out.println("Please choose a valid option from the menu above.");
            }
        } while (mainChoice != 0);

        sc.close();
    }

    private static void adminMenu(Scanner sc, HospitalService hospitalService) {
        int adminChoice;
        do {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Delete Patient");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Delete Doctor");
            System.out.println("7. Add Nurse");
            System.out.println("8. View Nurses");
            System.out.println("9. Delete Nurse");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice (0-9): ");

            while (!sc.hasNextInt()) {
                System.out.println("Input should be a number between 0 and 9. Please follow the instructions.");
                System.out.print("Enter your choice (0-9): ");
                sc.next();
            }

            adminChoice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (adminChoice) {
                case 1 -> hospitalService.addPatient();
                case 2 -> hospitalService.viewPatients();
                case 3 -> hospitalService.deletePatient();
                case 4 -> hospitalService.addDoctor();
                case 5 -> hospitalService.viewDoctors();
                case 6 -> hospitalService.deleteDoctor();
                case 7 -> hospitalService.addNurse();
                case 8 -> hospitalService.viewNurses();
                case 9 -> hospitalService.deleteNurse();
                case 0 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Please choose a valid option from the menu above.");
            }

        } while (adminChoice != 0);
    }

    private static void validateAndOpenPatientMenu(Scanner sc, HospitalService hospitalService) {
        int patientId = getValidInt(sc, "Please enter your Patient ID (only numbers): ");
        hospitalService.patientMenu(sc, patientId);
    }

    private static void validateAndOpenDoctorMenu(Scanner sc, HospitalService hospitalService) {
        int doctorId = getValidInt(sc, "Please enter your Doctor ID (only numbers): ");
        hospitalService.doctorMenu(sc, doctorId);
    }

    private static void validateAndOpenNurseMenu(Scanner sc, HospitalService hospitalService) {
        int nurseId = getValidInt(sc, "Please enter your Nurse ID (only numbers): ");
        hospitalService.nurseMenu(sc, nurseId);
    }

    private static int getValidInt(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter numbers only.");
            System.out.print(message);
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }
}

