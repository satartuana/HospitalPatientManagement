
package hospital;

public class Patient {

    private final int id;
    private final String name;
    private final int urgency;
    private final long arrivalTime;
    private String status;
    private long waitingTime;

    public Patient(int id, String name, int urgency, long arrivalTime) {
        this.id = id;
        this.name = name;
        this.urgency = urgency;
        this.arrivalTime = arrivalTime;
        this.status = "Waiting";
        this.waitingTime = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getUrgency() {
        return urgency;
    }

    public long getArrivalTime() {
        return arrivalTime;
    }

    public String getStatus() {
        return status;
    }

    public long getWaitingTime() {
        return waitingTime;
    }

    public void treat(long treatmentTime) {
        status = "Treated";
        waitingTime = treatmentTime - arrivalTime;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Name: " + name
                + " | Urgency: " + urgency
                + " | Status: " + status
                + " | Waiting Time: " + waitingTime;
    }
}

