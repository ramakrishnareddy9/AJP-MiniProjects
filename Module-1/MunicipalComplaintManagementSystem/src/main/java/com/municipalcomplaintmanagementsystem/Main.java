package com.municipalcomplaintmanagementsystem;

import com.municipalcomplaintmanagementsystem.dao.impl.CitizenDAOImpl;
import com.municipalcomplaintmanagementsystem.dao.impl.ComplaintDAOImpl;
import com.municipalcomplaintmanagementsystem.dao.impl.DepartmentDAOImpl;
import com.municipalcomplaintmanagementsystem.entity.Citizen;
import com.municipalcomplaintmanagementsystem.entity.Complaint;
import com.municipalcomplaintmanagementsystem.entity.ComplaintStatus;
import com.municipalcomplaintmanagementsystem.entity.Department;
import com.municipalcomplaintmanagementsystem.service.CitizenService;
import com.municipalcomplaintmanagementsystem.service.ComplaintService;
import com.municipalcomplaintmanagementsystem.service.DepartmentService;
import com.municipalcomplaintmanagementsystem.service.impl.CitizenServiceImpl;
import com.municipalcomplaintmanagementsystem.service.impl.ComplaintServiceImpl;
import com.municipalcomplaintmanagementsystem.service.impl.DepartmentServiceImpl;
import com.municipalcomplaintmanagementsystem.util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static CitizenService citizenService;
    private static DepartmentService departmentService;
    private static ComplaintService complaintService;

    public static void main(String[] args) {
        initializeServices();

        System.out.println("=================================================");
        System.out.println("   MUNICIPAL COMPLAINT MANAGEMENT SYSTEM");
        System.out.println("=================================================\n");

        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case 1 -> manageCitizens();
                    case 2 -> manageDepartments();
                    case 3 -> manageComplaints();
                    case 4 -> viewReports();
                    case 5 -> {
                        running = false;
                        System.out.println("\nThank you for using Municipal Complaint Management System!");
                    }
                    default -> System.out.println("\nInvalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }

        HibernateUtil.shutdown();
        scanner.close();
    }

    private static void initializeServices() {
        CitizenDAOImpl citizenDAO = new CitizenDAOImpl();
        DepartmentDAOImpl departmentDAO = new DepartmentDAOImpl();
        ComplaintDAOImpl complaintDAO = new ComplaintDAOImpl();

        citizenService = new CitizenServiceImpl(citizenDAO);
        departmentService = new DepartmentServiceImpl(departmentDAO);
        complaintService = new ComplaintServiceImpl(complaintDAO, citizenDAO, departmentDAO);
    }

    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Manage Citizens");
        System.out.println("2. Manage Departments");
        System.out.println("3. Manage Complaints");
        System.out.println("4. View Reports");
        System.out.println("5. Exit");
        System.out.println("=================");
    }

    private static void manageCitizens() {
        while (true) {
            System.out.println("\n=== CITIZEN MANAGEMENT ===");
            System.out.println("1. Register New Citizen");
            System.out.println("2. View All Citizens");
            System.out.println("3. Search Citizen by Email");
            System.out.println("4. Search Citizens by Name");
            System.out.println("5. Back to Main Menu");
            System.out.println("==========================");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> registerCitizen();
                case 2 -> viewAllCitizens();
                case 3 -> searchCitizenByEmail();
                case 4 -> searchCitizensByName();
                case 5 -> {
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void registerCitizen() {
        System.out.println("\n--- Register New Citizen ---");
        String name = getStringInput("Enter name: ");
        String email = getStringInput("Enter email: ");
        String phone = getStringInput("Enter phone: ");
        String address = getStringInput("Enter address: ");

        try {
            Citizen citizen = citizenService.registerCitizen(name, email, phone, address);
            System.out.println("\n✓ Citizen registered successfully!");
            System.out.println("Citizen ID: " + citizen.getId());
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    private static void viewAllCitizens() {
        System.out.println("\n--- All Citizens ---");
        List<Citizen> citizens = citizenService.getAllCitizens();

        if (citizens.isEmpty()) {
            System.out.println("No citizens found.");
            return;
        }

        System.out.println(String.format("%-5s %-20s %-30s %-15s", "ID", "Name", "Email", "Phone"));
        System.out.println("--------------------------------------------------------------------------------");
        for (Citizen citizen : citizens) {
            System.out.println(String.format("%-5d %-20s %-30s %-15s",
                    citizen.getId(),
                    citizen.getName(),
                    citizen.getEmail(),
                    citizen.getPhone()));
        }
    }

    private static void searchCitizenByEmail() {
        String email = getStringInput("Enter email: ");
        try {
            Citizen citizen = citizenService.getCitizenByEmail(email);
            if (citizen != null) {
                displayCitizenDetails(citizen);
            } else {
                System.out.println("Citizen not found.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchCitizensByName() {
        String name = getStringInput("Enter name to search: ");
        List<Citizen> citizens = citizenService.searchCitizensByName(name);

        if (citizens.isEmpty()) {
            System.out.println("No citizens found with that name.");
            return;
        }

        System.out.println(String.format("%-5s %-20s %-30s %-15s", "ID", "Name", "Email", "Phone"));
        System.out.println("--------------------------------------------------------------------------------");
        for (Citizen citizen : citizens) {
            System.out.println(String.format("%-5d %-20s %-30s %-15s",
                    citizen.getId(),
                    citizen.getName(),
                    citizen.getEmail(),
                    citizen.getPhone()));
        }
    }

    private static void displayCitizenDetails(Citizen citizen) {
        System.out.println("\n--- Citizen Details ---");
        System.out.println("ID: " + citizen.getId());
        System.out.println("Name: " + citizen.getName());
        System.out.println("Email: " + citizen.getEmail());
        System.out.println("Phone: " + citizen.getPhone());
        System.out.println("Address: " + citizen.getAddress());
        System.out.println("Registration Date: " + citizen.getRegistrationDate());
    }

    private static void manageDepartments() {
        while (true) {
            System.out.println("\n=== DEPARTMENT MANAGEMENT ===");
            System.out.println("1. Create New Department");
            System.out.println("2. View All Departments");
            System.out.println("3. Search Department by Name");
            System.out.println("4. Back to Main Menu");
            System.out.println("=============================");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> createDepartment();
                case 2 -> viewAllDepartments();
                case 3 -> searchDepartmentByName();
                case 4 -> {
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void createDepartment() {
        System.out.println("\n--- Create New Department ---");
        String name = getStringInput("Enter department name: ");
        String description = getStringInput("Enter description: ");
        String head = getStringInput("Enter head of department: ");
        String contact = getStringInput("Enter contact number: ");

        try {
            Department department = departmentService.createDepartment(name, description, head, contact);
            System.out.println("\n✓ Department created successfully!");
            System.out.println("Department ID: " + department.getId());
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    private static void viewAllDepartments() {
        System.out.println("\n--- All Departments ---");
        List<Department> departments = departmentService.getAllDepartments();

        if (departments.isEmpty()) {
            System.out.println("No departments found.");
            return;
        }

        System.out.println(String.format("%-5s %-25s %-20s %-15s", "ID", "Name", "Head", "Contact"));
        System.out.println("--------------------------------------------------------------------------------");
        for (Department dept : departments) {
            System.out.println(String.format("%-5d %-25s %-20s %-15s",
                    dept.getId(),
                    dept.getName(),
                    dept.getHeadOfDepartment(),
                    dept.getContactNumber()));
        }
    }

    private static void searchDepartmentByName() {
        String name = getStringInput("Enter department name: ");
        try {
            Department department = departmentService.getDepartmentByName(name);
            if (department != null) {
                displayDepartmentDetails(department);
            } else {
                System.out.println("Department not found.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayDepartmentDetails(Department dept) {
        System.out.println("\n--- Department Details ---");
        System.out.println("ID: " + dept.getId());
        System.out.println("Name: " + dept.getName());
        System.out.println("Description: " + dept.getDescription());
        System.out.println("Head: " + dept.getHeadOfDepartment());
        System.out.println("Contact: " + dept.getContactNumber());
    }

    private static void manageComplaints() {
        while (true) {
            System.out.println("\n=== COMPLAINT MANAGEMENT ===");
            System.out.println("1. Submit New Complaint");
            System.out.println("2. View All Complaints");
            System.out.println("3. View Complaints by Department");
            System.out.println("4. View Complaints by Citizen");
            System.out.println("5. View Complaints by Status");
            System.out.println("6. Update Complaint Status");
            System.out.println("7. Back to Main Menu");
            System.out.println("============================");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> submitComplaint();
                case 2 -> viewAllComplaints();
                case 3 -> viewComplaintsByDepartment();
                case 4 -> viewComplaintsByCitizen();
                case 5 -> viewComplaintsByStatus();
                case 6 -> updateComplaintStatus();
                case 7 -> {
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void submitComplaint() {
        System.out.println("\n--- Submit New Complaint ---");

        viewAllCitizens();
        Long citizenId = getLongInput("Enter Citizen ID: ");

        viewAllDepartments();
        Long departmentId = getLongInput("Enter Department ID: ");

        String title = getStringInput("Enter complaint title: ");
        String description = getStringInput("Enter complaint description: ");

        try {
            Complaint complaint = complaintService.submitComplaint(title, description, citizenId, departmentId);
            System.out.println("\n✓ Complaint submitted successfully!");
            System.out.println("Complaint ID: " + complaint.getId());
            System.out.println("Status: " + complaint.getStatus());
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    private static void viewAllComplaints() {
        System.out.println("\n--- All Complaints ---");
        List<Complaint> complaints = complaintService.getAllComplaints();

        if (complaints.isEmpty()) {
            System.out.println("No complaints found.");
            return;
        }

        displayComplaintsList(complaints);
    }

    private static void viewComplaintsByDepartment() {
        viewAllDepartments();
        Long departmentId = getLongInput("Enter Department ID: ");

        try {
            List<Complaint> complaints = complaintService.getComplaintsByDepartment(departmentId);
            if (complaints.isEmpty()) {
                System.out.println("No complaints found for this department.");
                return;
            }
            displayComplaintsList(complaints);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewComplaintsByCitizen() {
        Long citizenId = getLongInput("Enter Citizen ID: ");

        try {
            List<Complaint> complaints = complaintService.getComplaintsByCitizen(citizenId);
            if (complaints.isEmpty()) {
                System.out.println("No complaints found for this citizen.");
                return;
            }
            displayComplaintsList(complaints);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewComplaintsByStatus() {
        System.out.println("\n--- Select Status ---");
        System.out.println("1. SUBMITTED");
        System.out.println("2. IN_PROGRESS");
        System.out.println("3. RESOLVED");
        System.out.println("4. REJECTED");
        System.out.println("5. CLOSED");

        int choice = getIntInput("Enter choice: ");
        ComplaintStatus status = switch (choice) {
            case 1 -> ComplaintStatus.SUBMITTED;
            case 2 -> ComplaintStatus.IN_PROGRESS;
            case 3 -> ComplaintStatus.RESOLVED;
            case 4 -> ComplaintStatus.REJECTED;
            case 5 -> ComplaintStatus.CLOSED;
            default -> null;
        };

        if (status == null) {
            System.out.println("Invalid status!");
            return;
        }

        List<Complaint> complaints = complaintService.getComplaintsByStatus(status);
        if (complaints.isEmpty()) {
            System.out.println("No complaints found with status: " + status);
            return;
        }
        displayComplaintsList(complaints);
    }

    private static void updateComplaintStatus() {
        Long complaintId = getLongInput("Enter Complaint ID: ");

        System.out.println("\n--- Select New Status ---");
        System.out.println("1. SUBMITTED");
        System.out.println("2. IN_PROGRESS");
        System.out.println("3. RESOLVED");
        System.out.println("4. REJECTED");
        System.out.println("5. CLOSED");

        int choice = getIntInput("Enter choice: ");
        ComplaintStatus status = switch (choice) {
            case 1 -> ComplaintStatus.SUBMITTED;
            case 2 -> ComplaintStatus.IN_PROGRESS;
            case 3 -> ComplaintStatus.RESOLVED;
            case 4 -> ComplaintStatus.REJECTED;
            case 5 -> ComplaintStatus.CLOSED;
            default -> null;
        };

        if (status == null) {
            System.out.println("Invalid status!");
            return;
        }

        String resolution = null;
        if (status == ComplaintStatus.RESOLVED || status == ComplaintStatus.REJECTED) {
            resolution = getStringInput("Enter resolution details: ");
        }

        try {
            Complaint complaint = complaintService.updateComplaintStatus(complaintId, status, resolution);
            System.out.println("\n✓ Complaint status updated successfully!");
            System.out.println("New Status: " + complaint.getStatus());
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    private static void displayComplaintsList(List<Complaint> complaints) {
        System.out.println(String.format("%-5s %-30s %-15s %-20s", "ID", "Title", "Status", "Date Submitted"));
        System.out.println("--------------------------------------------------------------------------------");
        for (Complaint complaint : complaints) {
            System.out.println(String.format("%-5d %-30s %-15s %-20s",
                    complaint.getId(),
                    truncate(complaint.getTitle(), 30),
                    complaint.getStatus(),
                    complaint.getDateSubmitted().toLocalDate()));
        }
    }

    private static void viewReports() {
        System.out.println("\n=== REPORTS ===");
        System.out.println("1. Department-wise Complaint Summary");
        System.out.println("2. Status-wise Complaint Summary");
        System.out.println("3. Back to Main Menu");

        int choice = getIntInput("Enter your choice: ");

        switch (choice) {
            case 1 -> departmentWiseReport();
            case 2 -> statusWiseReport();
            case 3 -> {
                return;
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private static void departmentWiseReport() {
        System.out.println("\n--- Department-wise Complaint Summary ---");
        List<Department> departments = departmentService.getAllDepartments();

        if (departments.isEmpty()) {
            System.out.println("No departments found.");
            return;
        }

        System.out.println(String.format("%-5s %-25s %-10s %-10s %-10s",
                "ID", "Department", "Total", "Pending", "Resolved"));
        System.out.println("--------------------------------------------------------------------------------");

        for (Department dept : departments) {
            List<Complaint> allComplaints = complaintService.getComplaintsByDepartment(dept.getId());
            List<Complaint> pendingComplaints = complaintService.getComplaintsByDepartmentAndStatus(
                    dept.getId(), ComplaintStatus.SUBMITTED);
            List<Complaint> resolvedComplaints = complaintService.getComplaintsByDepartmentAndStatus(
                    dept.getId(), ComplaintStatus.RESOLVED);

            System.out.println(String.format("%-5d %-25s %-10d %-10d %-10d",
                    dept.getId(),
                    truncate(dept.getName(), 25),
                    allComplaints.size(),
                    pendingComplaints.size(),
                    resolvedComplaints.size()));
        }
    }

    private static void statusWiseReport() {
        System.out.println("\n--- Status-wise Complaint Summary ---");

        for (ComplaintStatus status : ComplaintStatus.values()) {
            List<Complaint> complaints = complaintService.getComplaintsByStatus(status);
            System.out.println(status + ": " + complaints.size() + " complaints");
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static Long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                long value = Long.parseLong(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static String truncate(String str, int length) {
        if (str == null)
            return "";
        return str.length() > length ? str.substring(0, length - 3) + "..." : str;
    }
}
