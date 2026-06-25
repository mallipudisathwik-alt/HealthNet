import java.util.Scanner;
import model.Patient;
import model.Appointment;
import model.EmergencyPatient;
import datastructures.BST;
import datastructures.MaxHeap;
import db.DatabaseManager;
import service.PatientService;
import service.AppointmentService;
import service.EmergencyService;
import service.RoutingService;
import algorithms.MergeSort;

import algorithms.Knapsack01;
import algorithms.FractionalKnapsack;


public class HealthNetMain {

    private static PatientService patientService;
    private static AppointmentService appointmentService;
    private static EmergencyService emergencyService;
    private static RoutingService routingService;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DatabaseManager db = new DatabaseManager();
        try {
            db.connect();
            db.createTables();
            System.out.println("Connected to PostgreSQL successfully.");
        } catch (Exception e) {
            System.out.println("PostgreSQL not available - using in-memory only.");
        }
        patientService = new PatientService(db);
        appointmentService = new AppointmentService(db);
        emergencyService = new EmergencyService(db);
        routingService = new RoutingService();

        int choice;
        do {
            displayMainMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: patientManagementMenu(); break;
                case 2: appointmentMenu(); break;
                case 3: emergencyMenu(); break;
                case 4: routingMenu(); break;
                case 5: reportsMenu(); break;
                case 6: resourceMenu(); break;
                case 7:
                    System.out.println("Exiting HealthNet. Stay healthy!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 7);
        sc.close();
    }

    // ===================== DISPLAY METHODS =====================

    private static void displayMainMenu() {
        System.out.println("\n=================================");
        System.out.println("   HEALTHNET - INTELLIGENT");
        System.out.println("   HOSPITAL RESOURCE MANAGEMENT");
        System.out.println("=================================");
        System.out.println("1. Patient Management");
        System.out.println("2. Appointment Scheduling");
        System.out.println("3. Emergency Queue");
        System.out.println("4. Hospital Routing");
        System.out.println("5. Reports");
        System.out.println("6. Resource Allocation");
        System.out.println("7. Exit");
        System.out.println("=================================");
    }

    private static void printSubmenuHeader(String title) {
        System.out.println("\n=================================");
        System.out.println("   " + title);
        System.out.println("=================================");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine(); // consume newline
        return val;
    }

    // ==================== MODULE 1: BST PATIENT MANAGEMENT ====================

    private static void patientManagementMenu() {
        int choice;
        do {
            printSubmenuHeader("PATIENT MANAGEMENT (BST)");
            System.out.println("1. Add Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Delete Patient");
            System.out.println("4. Display All Patients");
            System.out.println("5. Back to Main Menu");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    int age = readInt("Enter age: ");
                    System.out.print("Enter gender (M/F): ");
                    String gender = sc.nextLine();
                    System.out.print("Enter blood group: ");
                    String blood = sc.nextLine();
                    System.out.print("Enter disease: ");
                    String disease = sc.nextLine();
                    System.out.println(patientService.addPatient(name, age, gender, blood, disease));
                    break;
                }
                case 2: {
                    int id = readInt("Enter patient ID to search: ");
                    System.out.println(patientService.searchPatient(id));
                    break;
                }
                case 3: {
                    int id = readInt("Enter patient ID to delete: ");
                    System.out.println(patientService.deletePatient(id));
                    break;
                }
                case 4: {
                    System.out.println(patientService.displayAllPatients());
                    break;
                }
                case 5:
                    System.out.println("Returning to Main Menu.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // ==================== MODULE 2: APPOINTMENT SCHEDULING ====================

    private static void appointmentMenu() {
        int choice;
        do {
            printSubmenuHeader("APPOINTMENT SCHEDULING");
            System.out.println("1. Add Appointment");
            System.out.println("2. Display All Appointments");
            System.out.println("3. Detect Conflicts");
            System.out.println("4. Back to Main Menu");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    System.out.print("Enter patient name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter doctor name: ");
                    String dname = sc.nextLine();
                    int start = readInt("Enter start time (24h format, e.g., 9): ");
                    int end = readInt("Enter end time (24h format, e.g., 10): ");
                    System.out.println(appointmentService.addAppointment(pname, dname, start, end));
                    break;
                }
                case 2:
                    System.out.println(appointmentService.displayAll());
                    break;
                case 3:
                    System.out.println(appointmentService.detectConflicts());
                    break;
                case 4:
                    System.out.println("Returning to Main Menu.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    // ==================== MODULE 4: EMERGENCY QUEUE ====================

    private static void emergencyMenu() {
        int choice;
        do {
            printSubmenuHeader("EMERGENCY QUEUE (MAX HEAP)");
            System.out.println("1. Add Emergency Patient");
            System.out.println("2. Serve Highest Priority Patient");
            System.out.println("3. Display Queue");
            System.out.println("4. Back to Main Menu");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    System.out.print("Enter patient name: ");
                    String name = sc.nextLine();
                    int severity = readInt("Enter severity (4=Critical, 3=High, 2=Medium, 1=Low): ");
                    System.out.print("Enter condition: ");
                    String condition = sc.nextLine();
                    System.out.println(emergencyService.addEmergency(name, severity, condition));
                    break;
                }
                case 2:
                    System.out.println(emergencyService.serveNext());
                    break;
                case 3:
                    System.out.println(emergencyService.displayQueue());
                    break;
                case 4:
                    System.out.println("Returning to Main Menu.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    // ==================== MODULE 5: HOSPITAL ROUTING ====================

    private static void routingMenu() {
        int choice;
        do {
            printSubmenuHeader("HOSPITAL ROUTING (GRAPH)");
            System.out.println("1. Display Graph");
            System.out.println("2. BFS Traversal");
            System.out.println("3. DFS Traversal");
            System.out.println("4. Shortest Path (Dijkstra)");
            System.out.println("5. All Shortest Paths (Dijkstra)");
            System.out.println("6. Back to Main Menu");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    System.out.println(routingService.displayGraph());
                    break;
                case 2: {
                    int start = readInt("Enter start vertex (0-4): ");
                    if (start < 0 || start > 4) {
                        System.out.println("Invalid vertex. Use 0-4.");
                    } else {
                        System.out.println(routingService.bfsTraversal(start));
                    }
                    break;
                }
                case 3: {
                    int start = readInt("Enter start vertex (0-4): ");
                    if (start < 0 || start > 4) {
                        System.out.println("Invalid vertex. Use 0-4.");
                    } else {
                        System.out.println(routingService.dfsTraversal(start));
                    }
                    break;
                }
                case 4: {
                    int src = readInt("Enter source vertex (0-4): ");
                    int dest = readInt("Enter destination vertex (0-4): ");
                    if (src < 0 || src > 4 || dest < 0 || dest > 4) {
                        System.out.println("Invalid vertex. Use 0-4.");
                    } else {
                        System.out.println(routingService.shortestPath(src, dest));
                    }
                    break;
                }
                case 5: {
                    int src = readInt("Enter source vertex (0-4): ");
                    if (src < 0 || src > 4) {
                        System.out.println("Invalid vertex. Use 0-4.");
                    } else {
                        System.out.println(routingService.allShortestPaths(src));
                    }
                    break;
                }
                case 6:
                    System.out.println("Returning to Main Menu.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // ==================== MODULE 6: REPORTS ====================

    private static void reportsMenu() {
        int choice;
        do {
            printSubmenuHeader("REPORTS (SORTING)");
            System.out.println("1. Sort by Patient ID (Merge Sort)");
            System.out.println("2. Sort by Age (Merge Sort)");
            System.out.println("3. Back to Main Menu");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    Patient[] arr = patientService.getAllPatients();
                    if (arr.length == 0) {
                        System.out.println("No patients to sort.");
                        break;
                    }
                    System.out.println("--- Before Sorting (By ID) ---");
                    for (Patient p : arr) System.out.println("  " + p);
                    MergeSort.sortById(arr, arr.length);
                    System.out.println("--- After Sorting by ID (Merge Sort) ---");
                    for (Patient p : arr) System.out.println("  " + p);
                    break;
                }
                case 2: {
                    Patient[] arr = patientService.getAllPatients();
                    if (arr.length == 0) {
                        System.out.println("No patients to sort.");
                        break;
                    }
                    System.out.println("--- Before Sorting (By Age) ---");
                    for (Patient p : arr) System.out.println("  " + p);
                    MergeSort.sortByAge(arr, arr.length);
                    System.out.println("--- After Sorting by Age (Merge Sort) ---");
                    for (Patient p : arr) System.out.println("  " + p);
                    break;
                }
                case 3:
                    System.out.println("Returning to Main Menu.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

    // ==================== MODULE 7: RESOURCE ALLOCATION ====================

    private static void resourceMenu() {
        int choice;
        do {
            printSubmenuHeader("RESOURCE ALLOCATION (KNAPSACK)");
            System.out.println("1. Fractional Knapsack");
            System.out.println("2. 0/1 Knapsack");
            System.out.println("3. Back to Main Menu");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    int cap = readInt("Enter knapsack capacity: ");
                    FractionalKnapsack.Item[] items = new FractionalKnapsack.Item[] {
                        new FractionalKnapsack.Item("Beds", 10, 60),
                        new FractionalKnapsack.Item("Oxygen Cylinders", 20, 100),
                        new FractionalKnapsack.Item("Ventilators", 30, 120),
                        new FractionalKnapsack.Item("PPE Kits", 15, 75),
                        new FractionalKnapsack.Item("Medicines", 5, 40)
                    };
                    System.out.println(FractionalKnapsack.allocate(items, items.length, cap));
                    break;
                }
                case 2: {
                    int cap = readInt("Enter knapsack capacity: ");
                    Knapsack01.Item[] items = new Knapsack01.Item[] {
                        new Knapsack01.Item("MRI Machine", 40, 200),
                        new Knapsack01.Item("X-Ray Machine", 20, 100),
                        new Knapsack01.Item("Ventilator", 30, 150),
                        new Knapsack01.Item("Defibrillator", 15, 80),
                        new Knapsack01.Item("Ultrasound", 25, 120)
                    };
                    System.out.println(Knapsack01.allocate(items, items.length, cap));
                    break;
                }
                case 3:
                    System.out.println("Returning to Main Menu.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

}
