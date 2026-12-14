package hospital;

import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.Queue;
import java.util.Arrays;
import java.util.Comparator;

public class Simulation {

    public static void compareAlgorithms() {

        Patient[] patients =
                PatientGenerator.generatePatients(100);

        Arrays.sort(patients,
                Comparator.comparingLong(Patient::getArrivalTime));

        runSimulation(patients, false);
        runSimulation(patients, true);

        System.out.println("\n=== TIME COMPLEXITY ===");
        System.out.println("FIFO Queue: O(1) insert/remove");
        System.out.println("Priority Queue: O(log N) insert/remove");
    }

    private static void runSimulation(
            Patient[] patients, boolean usePriority) {

        Queue<Patient> fifo = new Queue<>();

        MinPQ<Patient> priority =
                new MinPQ<>(new PatientComparator());

        long[] total = new long[6];
        long[] maximum = new long[6];
        int[] count = new int[6];

        long totalWait = 0;
        long maxWait = 0;

        long currentTime = patients[0].getArrivalTime();

        int next = 0;
        int treated = 0;

        while (treated < patients.length) {

            while (next < patients.length &&
                    patients[next].getArrivalTime() <= currentTime) {

                if (usePriority) {
                    priority.insert(patients[next]);
                } else {
                    fifo.enqueue(patients[next]);
                }

                next++;
            }

            if (usePriority ? priority.isEmpty() : fifo.isEmpty()) {

                currentTime = patients[next].getArrivalTime();
                continue;
            }

            Patient patient = usePriority
                    ? priority.delMin()
                    : fifo.dequeue();

            long wait = currentTime - patient.getArrivalTime();

            int level = patient.getUrgency();

            total[level] += wait;
            maximum[level] = Math.max(maximum[level], wait);
            count[level]++;

            totalWait += wait;
            maxWait = Math.max(maxWait, wait);

            currentTime += 5;
            treated++;
        }

        System.out.println(usePriority
                ? "\n=== PRIORITY QUEUE ==="
                : "\n=== FIFO QUEUE ===");

        System.out.println("Patients treated: " + treated);

        System.out.printf("Average waiting time: %.2f minutes%n",
                (double) totalWait / treated);

        System.out.println("Maximum waiting time: "
                + maxWait + " minutes");

        System.out.println("\nUrgency | Count | Average | Maximum");

        for (int i = 1; i <= 5; i++) {

            if (count[i] == 0) {
                System.out.println(i + " | 0 | N/A | N/A");
                continue;
            }

            System.out.printf("%d | %d | %.2f | %d%n",
                    i, count[i],
                    (double) total[i] / count[i],
                    maximum[i]);
        }
    }
    public static void measurePerformance() {
        int[] sizes = {100, 1000, 10000};

        System.out.println("\n=== PERFORMANCE TEST ===");
        System.out.println("Patients | FIFO (ms) | Priority (ms)");

        for (int size : sizes) {
            Patient[] patients =
                    PatientGenerator.generatePatients(size);

            double fifoTime = 0;
            double priorityTime = 0;

            for (int repeat = 0; repeat < 10; repeat++) {
                Queue<Patient> fifo = new Queue<>();

                long start = System.nanoTime();

                for (Patient patient : patients) {
                    fifo.enqueue(patient);
                }

                while (!fifo.isEmpty()) {
                    fifo.dequeue();
                }

                fifoTime += System.nanoTime() - start;

                MinPQ<Patient> priority =
                        new MinPQ<>(new PatientComparator());

                start = System.nanoTime();

                for (Patient patient : patients) {
                    priority.insert(patient);
                }

                while (!priority.isEmpty()) {
                    priority.delMin();
                }

                priorityTime += System.nanoTime() - start;
            }

            System.out.printf("%d | %.4f | %.4f%n",
                    size,
                    fifoTime / 10000000.0,
                    priorityTime / 10000000.0);
        }
    }
}

