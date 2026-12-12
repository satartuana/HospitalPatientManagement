
package hospital;

public class PatientSorter {

    public static void insertionSort(Patient[] patients) {

        PatientComparator comparator =
                new PatientComparator();

        for (int i = 1; i < patients.length; i++) {

            Patient current = patients[i];
            int j = i - 1;

            while (j >= 0 &&
                    comparator.compare(patients[j], current) > 0) {

                patients[j + 1] = patients[j];
                j--;
            }

            patients[j + 1] = current;
        }
    }

    public static void displaySortedPatients() {

        Patient[] patients =
                PatientGenerator.generatePatients(100);

        insertionSort(patients);

        System.out.println("=== SORTED PATIENTS ===");

        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }
}

