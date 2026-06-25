import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

public class Analytics {
    // Array to hold the top 7 most frequent admission dates' counts
    private static int[] admissions = new int[7];

    public static void initializeFromData(List<Patient> patients) {
        if (patients == null || patients.isEmpty()) return;
        
        // Count frequencies of each admission date
        Map<String, Integer> dateCounts = new HashMap<>();
        for (Patient p : patients) {
            dateCounts.put(p.admissionDate, dateCounts.getOrDefault(p.admissionDate, 0) + 1);
        }

        // Sort by frequency descending
        List<Integer> counts = new ArrayList<>(dateCounts.values());
        Collections.sort(counts, Collections.reverseOrder());

        // Assign top 7 counts to our 7-day array
        for (int i = 0; i < 7 && i < counts.size(); i++) {
            admissions[i] = counts.get(i);
        }
    }

    public static int getAdmissionsBetween(int start, int end) {
        if (start < 0 || end > 6 || start > end) {
            return -1; // Invalid range
        }
        int sum = 0;
        for (int i = start; i <= end; i++) {
            sum += admissions[i];
        }
        return sum;
    }

    public static int getCumulativeAdmissionsUpTo(int day) {
        if (day < 0 || day > 6) {
            return -1; // Invalid day
        }
        int sum = 0;
        for (int i = 0; i <= day; i++) {
            sum += admissions[i];
        }
        return sum;
    }
}
