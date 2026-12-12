
package hospital;

import java.util.Comparator;

public class PatientComparator implements Comparator<Patient> {

    @Override
    public int compare(Patient p1, Patient p2) {

        int result = Integer.compare(
                p1.getUrgency(), p2.getUrgency());

        if (result == 0) {
            return Long.compare(
                    p1.getArrivalTime(), p2.getArrivalTime());
        }

        return result;
    }
}

