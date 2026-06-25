import java.util.PriorityQueue;

public class AppointmentTriage {
    private static class TriagePatient implements Comparable<TriagePatient> {
        Patient patient;
        int severityScore;

        public TriagePatient(Patient patient) {
            this.patient = patient;
            this.severityScore = calculateSeverity(patient);
        }

        private int calculateSeverity(Patient p) {
            int score = 0;
            // Higher age gets slightly higher priority
            score += p.age / 10; 
            
            // Critical heart rates get high priority
            if (p.heartRateBpm > 100 || p.heartRateBpm < 50) {
                score += 50;
            }
            
            // Critical sugar levels get high priority
            if (p.sugarLevelMgDl > 200 || p.sugarLevelMgDl < 70) {
                score += 40;
            }
            
            // Specific diseases might add to priority
            String d = p.disease.toLowerCase();
            if (d.contains("heart") || d.contains("stroke") || d.contains("cancer") || d.contains("severe")) {
                score += 100;
            } else if (d.contains("fever") || d.contains("flu")) {
                score += 20;
            }
            
            return score;
        }

        @Override
        public int compareTo(TriagePatient other) {
            // Max-Heap: Higher score should come first
            return Integer.compare(other.severityScore, this.severityScore);
        }
    }

    private PriorityQueue<TriagePatient> triageQueue;

    public AppointmentTriage() {
        triageQueue = new PriorityQueue<>();
    }

    public void addPatient(Patient p) {
        TriagePatient tp = new TriagePatient(p);
        triageQueue.add(tp);
        System.out.println("Patient " + p.name + " added to Triage with Severity Score: " + tp.severityScore);
    }

    public void callNextPatient() {
        if (triageQueue.isEmpty()) {
            System.out.println("No patients waiting in the Triage queue.");
        } else {
            TriagePatient next = triageQueue.poll();
            System.out.println("\n*** CALLING NEXT PATIENT ***");
            System.out.println("Name: " + next.patient.name);
            System.out.println("Severity Score: " + next.severityScore);
            System.out.println("Disease: " + next.patient.disease);
            System.out.println("Patient Details: " + next.patient.toString());
        }
    }

    public void viewWaitingList() {
        if (triageQueue.isEmpty()) {
            System.out.println("Triage queue is empty.");
            return;
        }
        
        System.out.println("\n--- Triage Waiting List (Ordered by Severity) ---");
        PriorityQueue<TriagePatient> copy = new PriorityQueue<>(triageQueue);
        int rank = 1;
        while (!copy.isEmpty()) {
            TriagePatient tp = copy.poll();
            System.out.println(rank + ". " + tp.patient.name + " | Score: " + tp.severityScore + " | Disease: " + tp.patient.disease);
            rank++;
        }
    }
}
