import java.util.*;

public class InfectionTracker {
    private Map<Integer, List<Patient>> adjList = new HashMap<>();
    private Map<Integer, Patient> patientMap = new HashMap<>();

    public void buildInfectionNetwork(List<Patient> patients) {
        if (patients == null) return;
        adjList.clear();
        patientMap.clear();

        for (Patient p : patients) {
            patientMap.put(p.patientId, p);
            adjList.put(p.patientId, new ArrayList<>());
        }

        // Connect patients with same city and disease
        for (int i = 0; i < patients.size(); i++) {
            for (int j = i + 1; j < patients.size(); j++) {
                Patient p1 = patients.get(i);
                Patient p2 = patients.get(j);
                if (p1.city.equalsIgnoreCase(p2.city) && p1.disease.equalsIgnoreCase(p2.disease)) {
                    adjList.get(p1.patientId).add(p2);
                    adjList.get(p2.patientId).add(p1);
                }
            }
        }
        System.out.println("Infection Network Built. Edges represent same city & disease.");
    }

    public void traceInfectionSpreadBFS(int startPatientId) {
        if (!patientMap.containsKey(startPatientId)) {
            System.out.println("Patient ID not found.");
            return;
        }

        Set<Integer> visited = new HashSet<>();
        Queue<Patient> queue = new LinkedList<>();

        Patient start = patientMap.get(startPatientId);
        queue.add(start);
        visited.add(start.patientId);

        System.out.println("--- BFS Infection Trace (Layered Spread) ---");
        while (!queue.isEmpty()) {
            Patient current = queue.poll();
            System.out.println("Traced: " + current.patientId + " - " + current.name + " (" + current.city + ", " + current.disease + ")");

            for (Patient neighbor : adjList.get(current.patientId)) {
                if (!visited.contains(neighbor.patientId)) {
                    visited.add(neighbor.patientId);
                    queue.add(neighbor);
                }
            }
        }
    }

    public void deepTraceInfectionSpreadDFS(int startPatientId) {
        if (!patientMap.containsKey(startPatientId)) {
            System.out.println("Patient ID not found.");
            return;
        }

        Set<Integer> visited = new HashSet<>();
        System.out.println("--- DFS Infection Trace (Deep Chain Spread) ---");
        dfsRec(patientMap.get(startPatientId), visited);
    }

    private void dfsRec(Patient current, Set<Integer> visited) {
        visited.add(current.patientId);
        System.out.println("Traced: " + current.patientId + " - " + current.name + " (" + current.city + ", " + current.disease + ")");

        for (Patient neighbor : adjList.get(current.patientId)) {
            if (!visited.contains(neighbor.patientId)) {
                dfsRec(neighbor, visited);
            }
        }
    }
}
