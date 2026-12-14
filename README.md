# Hospital Patient Management System

## 1. Project Description

A Java-based Hospital Patient Management System developed for the Data Structures and Algorithms term project using the Princeton algs4 library.

The system manages patient registration, prioritizes patients according to medical urgency, analyzes waiting times, and compares FIFO Queue and Priority Queue algorithms through simulation and execution time measurements.

## 2. Project Objectives

- Apply data structures and algorithms to a practical problem.
- Manage patient records efficiently.
- Prioritize urgent medical cases.
- Compare FIFO Queue and Priority Queue performance.
- Analyze time and space complexity.
- Evaluate execution time using different dataset sizes.
- Apply object-oriented programming principles.
- Analyze the trade-off between computational efficiency and medical priority.

## 3. Features

- Patient registration
- Priority-based patient treatment
- Display waiting and treated patients
- Patient search by ID
- Patient sorting using Insertion Sort
- Longest waiting time analysis
- Automatic generation of 100 patients
- FIFO and Priority Queue simulation
- Waiting time analysis for each urgency level
- Execution time performance analysis
- Performance testing with 100, 1,000 and 10,000 patients
- Average execution time calculation over 10 repetitions
- End-of-shift reporting
- Duplicate patient ID validation
- Invalid urgency level validation
- Empty waiting list handling
- Invalid menu input handling

## 4. System Design and Architecture

The system is developed using Java and object-oriented programming principles. The project is divided into seven Java classes to improve code organization and maintainability.

| Class | Description |
|---|---|
| Main.java | Main menu and user interaction |
| Patient.java | Patient data model |
| HospitalSystem.java | Hospital management operations |
| PatientComparator.java | Urgency and arrival time comparison |
| PatientGenerator.java | Synthetic patient data generation |
| PatientSorter.java | Insertion Sort implementation |
| Simulation.java | Waiting time simulation and execution time measurement |

### UML Class Diagram

```mermaid
classDiagram
    Main ..> HospitalSystem
    Main ..> PatientSorter
    Main ..> Simulation
    Main ..> PatientGenerator
    Main ..> Patient

    HospitalSystem --> Patient
    HospitalSystem ..> PatientComparator

    PatientSorter ..> Patient
    PatientSorter ..> PatientComparator
    PatientSorter ..> PatientGenerator

    Simulation ..> Patient
    Simulation ..> PatientGenerator
    Simulation ..> PatientComparator

    PatientGenerator ..> Patient
    PatientComparator ..> Patient

    class Patient {
        -int id
        -String name
        -int urgency
        -long arrivalTime
        -String status
        -long waitingTime
    }

    class HospitalSystem {
        +registerPatient()
        +treatNextPatient()
        +displayWaitingList()
        +findPatient()
        +displayTreatedPatients()
        +displayLongestWait()
        +generateReport()
    }

    class Main {
        +main()
    }

    class PatientComparator {
        +compare()
    }

    class PatientGenerator {
        +generatePatients()
    }

    class PatientSorter {
        +insertionSort()
        +displaySortedPatients()
    }

    class Simulation {
        +compareAlgorithms()
        -runSimulation()
        +measurePerformance()
    }
```

## 5. Data Structures and Algorithms

| Data Structure / Algorithm | Purpose |
|---|---|
| FIFO Queue | Store treated patients and simulate FIFO treatment |
| Min Priority Queue (MinPQ) | Prioritize patients by medical urgency |
| Max Priority Queue (MaxPQ) | Identify the longest waiting treated patient |
| Separate Chaining Hash Table | Search patients by ID |
| Insertion Sort | Sort patients by urgency and arrival time |
| Comparator | Compare patient priorities |
| Arrays.sort | Sort simulation patients by arrival time |

### 5.1 Time Complexity Analysis

| Operation | Time Complexity |
|---|---|
| FIFO Queue insertion | O(1) |
| FIFO Queue removal | O(1) |
| Min Priority Queue insertion | O(log N) amortized |
| Min Priority Queue removal | O(log N) amortized |
| Max Priority Queue maximum access | O(1) |
| Hash Table average search | O(1) |
| Insertion Sort best case | O(N) |
| Insertion Sort worst case | O(N²) |
| FIFO processing of N patients | O(N) |
| Priority Queue processing of N patients | O(N log N) |

The total processing complexities describe the insertion and removal of N patients, excluding dataset generation and preliminary sorting.

### 5.2 Space Complexity Analysis

| Data Structure / Algorithm | Space Complexity |
|---|---|
| FIFO Queue | O(N) |
| Min Priority Queue | O(N) |
| Max Priority Queue | O(N) |
| Hash Table | O(N) |
| Insertion Sort | O(1) auxiliary space |
| Simulation statistics arrays | O(1) |
| Performance measurement | O(N) |

The overall space complexity of the system is O(N), where N represents the number of patients.

## 6. Requirements

- Java JDK
- IntelliJ IDEA
- Princeton algs4 library

The Princeton algs4 library is included in the repository.

## 7. Installation and Execution

1. Download or clone the repository.
2. Open the project folder in IntelliJ IDEA.
3. Configure the Java SDK.
4. Mark the src folder as Sources Root.
5. Add Library/algs4.jar to the project libraries.
6. Open src/hospital/Main.java.
7. Run the Main class.
8. Select an operation from the console menu.

## 8. Application Menu

| Option | Operation |
|---|---|
| 1 | Register Patient |
| 2 | Treat Next Patient |
| 3 | Display Waiting Patients |
| 4 | Search Patient |
| 5 | Display Treated Patients |
| 6 | Display Longest Waiting Time |
| 7 | Generate 100 Patients |
| 8 | Compare FIFO and Priority Queue |
| 9 | Sort Patients |
| 10 | Generate Report |
| 0 | Exit |

### Option 8: Algorithm Comparison

Selecting option 8 automatically executes both simulation methods:

```java
Simulation.compareAlgorithms();
Simulation.measurePerformance();
```

The first method compares patient waiting times using FIFO Queue and Priority Queue.

The second method measures the execution time of both data structures using three different dataset sizes.

## 9. Dataset

The PatientGenerator class generates synthetic patient data for simulation and testing.

Each patient contains:

- Unique patient ID
- Patient name
- Urgency level from 1 to 5
- Arrival time
- Treatment status
- Waiting time

Urgency level 1 represents the highest priority, while urgency level 5 represents the lowest priority.

A fixed random seed of 42 ensures reproducible patient generation.

The waiting time simulation uses a patient arrival interval of 2 minutes and a treatment duration of 5 minutes.

Before the waiting time simulation, patients are sorted according to their arrival times.

The waiting time comparison uses 100 patients. Execution time performance is evaluated using 100, 1,000 and 10,000 patients.

## 10. Input Validation

The system handles the following situations:

- Duplicate patient IDs
- Invalid urgency levels
- Patient not found
- Empty waiting lists
- Empty reports
- Non-integer menu input
- Invalid menu choices

## 11. Testing and Results

The following 16 test scenarios were performed and documented using a total of 16 screenshots:

1. Patient registration
2. Patient priority
3. Patient treatment
4. Patient search
5. Display treated patients
6. Longest waiting time
7. Generate 100 patients
8. Algorithm comparison
9. Patient sorting
10. Invalid urgency level
11. Duplicate patient ID
12. Patient not found
13. Empty waiting list
14. Empty report
15. End-of-shift report
16. Execution time performance measurement

### Test Documentation

The final test archive contains 16 screenshots documenting application functionality, input validation, simulation results and execution time performance.

Download the complete test documentation:

[Test_Results_final.zip](Test_Results_final.zip)

## 12. Performance Analysis and Comparison

### 12.1 Waiting Time Performance Metrics

The FIFO Queue and Priority Queue algorithms were compared using the same dataset of 100 patients.

| Performance Metric | FIFO Queue | Priority Queue |
|---|---:|---:|
| Total patients | 100 | 100 |
| Average waiting time | 148.50 min | 148.50 min |
| Maximum waiting time | 297 min | 399 min |
| Urgency level 1 average waiting time | 126.95 min | 2.86 min |
| Insertion complexity | O(1) | O(log N) amortized |
| Removal complexity | O(1) | O(log N) amortized |

The simulation also reports patient count, average waiting time and maximum waiting time for each urgency level from 1 to 5.

### 12.2 Result Analysis

The Priority Queue reduced the average waiting time for urgency level 1 patients from 126.95 minutes to 2.86 minutes, representing a reduction of approximately 97.75%.

Although the overall average waiting time remained unchanged, the Priority Queue provided faster treatment for urgent patients.

However, the maximum waiting time increased from 297 to 399 minutes, demonstrating the trade-off between medical priority and maximum waiting time.

### 12.3 Execution Time Measurement Methodology

The measurePerformance() method evaluates the computational performance of FIFO Queue and Priority Queue.

The measurement procedure includes:

- Three dataset sizes: 100, 1,000 and 10,000 patients.
- Identical patient data for both data structures at each dataset size.
- Ten repetitions for each dataset size.
- Insertion of all patients into each data structure.
- Removal of all patients from each data structure.
- Execution time measurement using System.nanoTime().
- Calculation of average execution time in milliseconds.

Dataset generation and queue construction are performed outside the measured time intervals.

The average execution time is calculated using the following formula:

```text
Average Time (ms) = Total Time (ns) / (10 × 1,000,000)
```

The execution time measurement evaluates data structure operations rather than simulated patient waiting times.

### 12.4 Execution Time Performance Results

| Number of Patients | FIFO (ms) | Priority Queue (ms) |
|---:|---:|---:|
| 100 | 0.0139 | 0.0937 |
| 1,000 | 0.1019 | 0.3335 |
| 10,000 | 0.2109 | 2.3729 |

The measured results show that FIFO Queue has a lower execution time than Priority Queue for all three dataset sizes.

As the number of patients increases, the measured execution time of both algorithms increases.

These observations are consistent with the theoretical processing complexities:

- FIFO Queue: O(N)
- Priority Queue: O(N log N)

However, Priority Queue is more suitable for urgency-based hospital patient management because it prioritizes urgent medical cases.

### 12.5 Performance Measurement Limitations

Execution times may vary depending on hardware, JVM conditions, garbage collection and system workload.

The benchmark uses ten repetitions without a separate JVM warm-up phase. Therefore, the measured values should be considered experimental results rather than universal performance guarantees.

The execution time results measure computational efficiency, while the waiting time simulation measures patient scheduling effectiveness.

## 13. Project Structure

```text
HospitalPatientManagement/
├── src/
│   └── hospital/
│       ├── Main.java
│       ├── Patient.java
│       ├── HospitalSystem.java
│       ├── PatientComparator.java
│       ├── PatientGenerator.java
│       ├── PatientSorter.java
│       └── Simulation.java
├── Library/
│   └── algs4.jar
├── .gitignore
├── Test_Results_final.zip
├── Final Project Report (PDF)
└── README.md
```

### Project Documentation

The repository includes:

- Complete Java source code
- Princeton algs4 library
- README documentation
- UML class diagram
- Final project report in PDF format
- Test archive containing 16 screenshots
- Waiting time simulation results
- Execution time performance results

## 14. Conclusion

The Hospital Patient Management System was developed using Java and the Princeton algs4 library.

The project demonstrates the practical application of data structures, algorithms and object-oriented programming in a simulated hospital environment.

The simulation results demonstrate that Priority Queue significantly reduces waiting times for urgent patients compared to FIFO Queue.

The execution time measurements demonstrate that FIFO Queue is computationally faster for the tested dataset sizes.

Nevertheless, Priority Queue provides a more appropriate scheduling approach when medical urgency is the primary consideration.

The project evaluates algorithm efficiency through time complexity, space complexity, waiting time simulation and execution time performance analysis.

Performance measurements were conducted using 100, 1,000 and 10,000 patients, with ten repetitions for each dataset size.

The final test documentation includes 16 screenshots demonstrating the functionality and performance of the system.

This system is an educational simulation and is not intended for real clinical use.

## 15. References

- Princeton Algorithms: https://algs4.cs.princeton.edu/
- Oracle Java Documentation: https://docs.oracle.com/en/java/

## 16. Author

- GitHub: satartuana
- University: International Balkan University
- Department: Artificial Intelligence Engineering
- Course: Data Structures and Algorithms
- Academic Year: 2026-2027

## GitHub Repository

https://github.com/satartuana/HospitalPatientManagement
