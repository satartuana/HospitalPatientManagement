
package hospital;

import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.MaxPQ;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.SeparateChainingHashST;

public class HospitalSystem {

    private final MinPQ<Patient> waitingList;
    private final Queue<Patient> treatedPatients;
    private final SeparateChainingHashST<Integer, Patient> patients;

    public HospitalSystem() {
        waitingList = new MinPQ<>(new PatientComparator());
        treatedPatients = new Queue<>();
        patients = new SeparateChainingHashST<>();
    }

    public void registerPatient(Patient patient) {

        if (patient.getUrgency() < 1 || patient.getUrgency() > 5) {
            System.out.println("Invalid urgency level.");
            return;
        }

        if (patients.contains(patient.getId())) {
            System.out.println("Patient ID already exists.");
            return;
        }

        patients.put(patient.getId(), patient);
        waitingList.insert(patient);

        System.out.println("Patient registered successfully.");
    }

    public void treatNextPatient(long currentTime) {

        if (waitingList.isEmpty()) {
            System.out.println("No waiting patients.");
            return;
        }

        if (currentTime < waitingList.min().getArrivalTime()) {
            System.out.println("Invalid treatment time.");
            return;
        }

        Patient patient = waitingList.delMin();
        patient.treat(currentTime);
        treatedPatients.enqueue(patient);

        System.out.println("Treated: " + patient);
    }

    public void displayWaitingList() {

        if (waitingList.isEmpty()) {
            System.out.println("Waiting list is empty.");
            return;
        }

        for (Patient patient : waitingList) {
            System.out.println(patient);
        }
    }

    public void findPatient(int id) {

        if (patients.contains(id)) {
            System.out.println(patients.get(id));
        } else {
            System.out.println("Patient not found.");
        }
    }

    public void displayTreatedPatients() {

        for (Patient patient : treatedPatients) {
            System.out.println(patient);
        }
    }

    public void displayLongestWait() {

        MaxPQ<Patient> longestWait = new MaxPQ<>(
                (a, b) -> Long.compare(
                        a.getWaitingTime(),
                        b.getWaitingTime()));

        for (Patient patient : treatedPatients) {
            longestWait.insert(patient);
        }

        if (!longestWait.isEmpty()) {
            System.out.println(longestWait.max());
        } else {
            System.out.println("No treated patients.");
        }
    }
    public void generateReport() {

        System.out.println("\n=== END-OF-SHIFT REPORT ===");

        System.out.println("Total treated patients: "
                + treatedPatients.size());

        System.out.println("Remaining patients: "
                + waitingList.size());

        long[] total = new long[6];
        int[] count = new int[6];

        java.util.ArrayList<Patient> sorted =
                new java.util.ArrayList<>();

        for (Patient patient : treatedPatients) {

            int level = patient.getUrgency();

            total[level] += patient.getWaitingTime();
            count[level]++;
            sorted.add(patient);
        }

        System.out.println("\nAverage waiting time by urgency:");

        for (int i = 1; i <= 5; i++) {

            if (count[i] > 0) {
                System.out.printf("Urgency %d: %.2f minutes%n",
                        i, (double) total[i] / count[i]);
            } else {
                System.out.println("Urgency " + i + ": N/A");
            }
        }

        System.out.println("\nLongest waiting patient:");
        displayLongestWait();

        sorted.sort((a, b) -> Long.compare(
                b.getWaitingTime(), a.getWaitingTime()));

        System.out.println("\nTreated patients sorted by waiting time:");

        for (Patient patient : sorted) {
            System.out.println(patient);
        }
    }
}

