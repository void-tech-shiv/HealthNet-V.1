import java.util.*;
import java.io.FileWriter;
import java.io.IOException;

public class ReportGenerator {

    public void generateFullReport(List<Patient> patients) {
        if (patients == null || patients.isEmpty()) {
            System.out.println("No patients available to generate a report.");
            return;
        }

        System.out.println("\n=============================================");
        System.out.println("        HOSPITAL DATA ANALYTICS REPORT       ");
        System.out.println("=============================================");

        generateDiseaseDemographics(patients);
        generateCityDistribution(patients);
        generateCriticalPatientsAlert(patients);

        System.out.println("=============================================");
        System.out.println("             END OF REPORT                   ");
        System.out.println("=============================================\n");
        
        exportReportToFile(patients);
    }

    private void generateDiseaseDemographics(List<Patient> patients) {
        // Using HashMap (DSA Hash Table) to aggregate data
        Map<String, Integer> diseaseCount = new HashMap<>();
        Map<String, Integer> diseaseAgeSum = new HashMap<>();

        for (Patient p : patients) {
            String disease = p.disease;
            diseaseCount.put(disease, diseaseCount.getOrDefault(disease, 0) + 1);
            diseaseAgeSum.put(disease, diseaseAgeSum.getOrDefault(disease, 0) + p.age);
        }

        System.out.println("\n--- 1. DISEASE DEMOGRAPHICS ---");
        for (String disease : diseaseCount.keySet()) {
            int count = diseaseCount.get(disease);
            int avgAge = diseaseAgeSum.get(disease) / count;
            System.out.println("- " + disease + ": " + count + " patients (Avg Age: " + avgAge + ")");
        }
    }

    private void generateCityDistribution(List<Patient> patients) {
        // Using HashMap to count, then custom Sorting (DSA Sorting)
        Map<String, Integer> cityCount = new HashMap<>();
        for (Patient p : patients) {
            cityCount.put(p.city, cityCount.getOrDefault(p.city, 0) + 1);
        }

        // Move to a list to sort by count descending
        List<Map.Entry<String, Integer>> sortedCities = new ArrayList<>(cityCount.entrySet());
        sortedCities.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        System.out.println("\n--- 2. PATIENT DISTRIBUTION BY CITY ---");
        for (Map.Entry<String, Integer> entry : sortedCities) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue() + " patients");
        }
    }

    private void generateCriticalPatientsAlert(List<Patient> patients) {
        // Linear Search (DSA-1 Array Traversal)
        System.out.println("\n--- 3. CRITICAL VITALS ALERT ---");
        int criticalCount = 0;
        
        for (Patient p : patients) {
            if (p.heartRateBpm > 100 || p.heartRateBpm < 50 || p.sugarLevelMgDl > 200) {
                System.out.println("! URGENT: " + p.name + " (ID: " + p.patientId + ") | HR: " + p.heartRateBpm + " | Sugar: " + p.sugarLevelMgDl);
                criticalCount++;
            }
        }
        
        if (criticalCount == 0) {
            System.out.println("No patients currently show critical vitals.");
        } else {
            System.out.println("\nTotal Critical Patients: " + criticalCount);
        }
    }

    private void exportReportToFile(List<Patient> patients) {
        try (FileWriter writer = new FileWriter("Hospital_Report.txt")) {
            writer.write("HOSPITAL DATA ANALYTICS REPORT\n");
            writer.write("=============================================\n");
            writer.write("Total Admitted Patients: " + patients.size() + "\n\n");

            // 1. Disease Demographics
            writer.write("--- 1. DISEASE DEMOGRAPHICS ---\n");
            Map<String, Integer> diseaseCount = new HashMap<>();
            Map<String, Integer> diseaseAgeSum = new HashMap<>();
            for (Patient p : patients) {
                String disease = p.disease;
                diseaseCount.put(disease, diseaseCount.getOrDefault(disease, 0) + 1);
                diseaseAgeSum.put(disease, diseaseAgeSum.getOrDefault(disease, 0) + p.age);
            }
            for (String disease : diseaseCount.keySet()) {
                int count = diseaseCount.get(disease);
                int avgAge = diseaseAgeSum.get(disease) / count;
                writer.write("- " + disease + ": " + count + " patients (Avg Age: " + avgAge + ")\n");
            }
            writer.write("\n");

            // 2. City Distribution
            writer.write("--- 2. PATIENT DISTRIBUTION BY CITY ---\n");
            Map<String, Integer> cityCount = new HashMap<>();
            for (Patient p : patients) {
                cityCount.put(p.city, cityCount.getOrDefault(p.city, 0) + 1);
            }
            List<Map.Entry<String, Integer>> sortedCities = new ArrayList<>(cityCount.entrySet());
            sortedCities.sort((a, b) -> b.getValue().compareTo(a.getValue()));
            for (Map.Entry<String, Integer> entry : sortedCities) {
                writer.write("- " + entry.getKey() + ": " + entry.getValue() + " patients\n");
            }
            writer.write("\n");
            
            // 3. Critical Patients
            writer.write("--- 3. CRITICAL PATIENTS ---\n");
            int criticalCount = 0;
            for (Patient p : patients) {
                if (p.heartRateBpm > 100 || p.heartRateBpm < 50 || p.sugarLevelMgDl > 200) {
                    writer.write("! URGENT: Patient ID: " + p.patientId + " | Name: " + p.name + " | HR: " + p.heartRateBpm + " | Sugar: " + p.sugarLevelMgDl + " | Disease: " + p.disease + "\n");
                    criticalCount++;
                }
            }
            if (criticalCount == 0) {
                writer.write("No patients currently show critical vitals.\n");
            } else {
                writer.write("\nTotal Critical Patients: " + criticalCount + "\n");
            }

            System.out.println("Report has been successfully exported to 'Hospital_Report.txt' in your project folder.");
        } catch (IOException e) {
            System.out.println("Failed to export report to file: " + e.getMessage());
        }
    }
}
