import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PriorityManager {

    static class PriorityPatient implements Comparable<PriorityPatient> {
        int patientId;
        String name;
        int severityScore;

        public PriorityPatient(int patientId, String name, int severityScore) {
            this.patientId = patientId;
            this.name = name;
            this.severityScore = severityScore;
        }

        @Override
        public int compareTo(PriorityPatient other) {
            // Descending order of severity
            return Integer.compare(other.severityScore, this.severityScore);
        }

        @Override
        public String toString() {
            return "ID: " + patientId + ", Name: " + name + ", Severity: " + severityScore;
        }
    }

    private static List<PriorityPatient> priorityPatients = new ArrayList<>();

    public static void loadDummyPatients() {
        priorityPatients.clear();
        priorityPatients.add(new PriorityPatient(101, "Alice", 85));
        priorityPatients.add(new PriorityPatient(102, "Bob", 40));
        priorityPatients.add(new PriorityPatient(103, "Charlie", 95));
        priorityPatients.add(new PriorityPatient(104, "David", 60));
        priorityPatients.add(new PriorityPatient(105, "Eve", 75));
        System.out.println("5 dummy patients loaded with severity scores.");
    }

    public static void sortPatients() {
        if (priorityPatients.isEmpty()) {
            System.out.println("No patients loaded. Please add severity scores first.");
            return;
        }
        Collections.sort(priorityPatients);
        System.out.println("Patients sorted by severity (Descending).");
    }

    public static void displayPriorityRanking() {
        if (priorityPatients.isEmpty()) {
            System.out.println("No patients to display.");
            return;
        }
        System.out.println("Priority Ranking (Highest Severity First):");
        for (PriorityPatient p : priorityPatients) {
            System.out.println(p.toString());
        }
    }
}
