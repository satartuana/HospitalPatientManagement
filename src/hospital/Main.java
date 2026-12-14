
package hospital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HospitalSystem hospital = new HospitalSystem();

        long currentTime = 200;
        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println(" HOSPITAL PATIENT MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Register Patient");
            System.out.println("2. Treat Next Patient");
            System.out.println("3. Display Waiting Patients");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Treated Patients");
            System.out.println("6. Display Longest Waiting Time");
            System.out.println("7. Generate 100 Patients");
            System.out.println("8. Compare FIFO and Priority Queue");
            System.out.println("9. Sort Patients");
            System.out.println("10. Generate Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("Invalid input.");
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Patient ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Patient Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Urgency (1-5): ");
                    int urgency = scanner.nextInt();
                    scanner.nextLine();

                    hospital.registerPatient(
                            new Patient(id, name,
                                    urgency, currentTime));
                    break;

                case 2:
                    hospital.treatNextPatient(currentTime);
                    currentTime += 5;
                    break;

                case 3:
                    hospital.displayWaitingList();
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    hospital.findPatient(searchId);
                    break;

                case 5:
                    hospital.displayTreatedPatients();
                    break;

                case 6:
                    hospital.displayLongestWait();
                    break;

                case 7:
                    Patient[] patients =
                            PatientGenerator.generatePatients(100);

                    for (Patient patient : patients) {
                        hospital.registerPatient(patient);
                    }
                    System.out.println("Patient generation completed.");
                    break;

                case 8:
                    Simulation.compareAlgorithms();
                    Simulation.measurePerformance();
                    break;


                case 9:
                    PatientSorter.displaySortedPatients();
                    break;
                case 10:
                    hospital.generateReport();
                    break;
                case 0:
                    running = false;
                    System.out.println("Program closed.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}

