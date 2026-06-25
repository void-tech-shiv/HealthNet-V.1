import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class ResourceOptimizer {

    static class Stay implements Comparable<Stay> {
        int patientId;
        long start;
        long end;
        public Stay(int patientId, long start, long end) {
            this.patientId = patientId; this.start = start; this.end = end;
        }
        public int compareTo(Stay other) {
            return Long.compare(this.end, other.end);
        }
    }

    public static void scheduleICUBeds(List<Patient> patients) {
        if (patients == null || patients.isEmpty()) return;
        SimpleDateFormat sdf1 = new SimpleDateFormat("MM/dd/yyyy");
        SimpleDateFormat sdf2 = new SimpleDateFormat("MM-dd-yyyy");
        List<Stay> stays = new ArrayList<>();
        
        for (Patient p : patients) {
            try {
                Date start = p.admissionDate.contains("/") ? sdf1.parse(p.admissionDate) : sdf2.parse(p.admissionDate);
                Date end = p.dischargeDate.contains("/") ? sdf1.parse(p.dischargeDate) : sdf2.parse(p.dischargeDate);
                if (start != null && end != null) {
                    stays.add(new Stay(p.patientId, start.getTime(), end.getTime()));
                }
            } catch (ParseException e) {
                // Ignore parse errors
            }
        }
        
        Collections.sort(stays);
        int maxPatients = 0;
        long lastEndTime = 0;
        List<Integer> scheduledIds = new ArrayList<>();

        for (Stay s : stays) {
            if (s.start >= lastEndTime) {
                maxPatients++;
                lastEndTime = s.end;
                scheduledIds.add(s.patientId);
            }
        }
        System.out.println("Maximum sequentially treatable patients in 1 ICU bed: " + maxPatients);
        System.out.println("Scheduled Patient IDs (first 10): " + scheduledIds.subList(0, Math.min(10, scheduledIds.size())));
    }

    public static void emergencyAirliftTriage(List<Patient> patients, int maxWeightCapacity) {
        if (patients == null || patients.isEmpty() || maxWeightCapacity <= 0) return;
        int n = patients.size();
        
        // Severity score heuristic: age + sugarLevel / 2
        int[] weights = new int[n];
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = patients.get(i).weightKg;
            values[i] = patients.get(i).age + (patients.get(i).sugarLevelMgDl / 2);
        }
        
        int[][] dp = new int[n + 1][maxWeightCapacity + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= maxWeightCapacity; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i - 1][w], values[i - 1] + dp[i - 1][w - weights[i - 1]]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        
        System.out.println("Maximum severity score saved in airlift: " + dp[n][maxWeightCapacity]);
        System.out.print("Selected Patients: ");
        int res = dp[n][maxWeightCapacity];
        int w = maxWeightCapacity;
        for (int i = n; i > 0 && res > 0; i--) {
            if (res == dp[i - 1][w]) continue;
            else {
                System.out.print(patients.get(i - 1).name + " ");
                res = res - values[i - 1];
                w = w - weights[i - 1];
            }
        }
        System.out.println();
    }

    public static void calculatePharmacyDosage(int targetDosage) {
        int[] coins = {10, 25, 50, 100};
        int[] dp = new int[targetDosage + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        
        for (int i = 1; i <= targetDosage; i++) {
            for (int coin : coins) {
                if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        
        if (dp[targetDosage] == Integer.MAX_VALUE) {
            System.out.println("Cannot make exactly " + targetDosage + "mg using standard pills.");
        } else {
            System.out.println("Minimum standard pills required for " + targetDosage + "mg: " + dp[targetDosage]);
        }
    }
}
