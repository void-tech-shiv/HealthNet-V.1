import java.util.*;

public class AdvancedSorter {

    // 11. QuickSort by Heart Rate (Descending)
    public static void sortPatientsByHeartRate(List<Patient> list) {
        quickSort(list, 0, list.size() - 1);
        System.out.println("Patients sorted by Heart Rate (Highest First).");
    }
    private static void quickSort(List<Patient> a, int low, int high) {
        if (low < high) {
            int pi = partition(a, low, high);
            quickSort(a, low, pi - 1);
            quickSort(a, pi + 1, high);
        }
    }
    private static int partition(List<Patient> a, int low, int high) {
        int pivot = a.get(high).heartRateBpm;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (a.get(j).heartRateBpm > pivot) { // Descending
                i++;
                Collections.swap(a, i, j);
            }
        }
        Collections.swap(a, i + 1, high);
        return i + 1;
    }

    // 12. Max HeapSort by Sugar Level (Descending)
    public static void sortPatientsBySugarLevel(List<Patient> list) {
        int n = list.size();
        for (int i = n / 2 - 1; i >= 0; i--) heapifyMax(list, n, i);
        for (int i = n - 1; i >= 0; i--) {
            Collections.swap(list, 0, i);
            heapifyMax(list, i, 0);
        }
        // Since we want descending, we can either use MinHeap logic or reverse the MaxHeap result.
        // Standard HeapSort with max-heap yields ascending array. We will reverse it.
        Collections.reverse(list);
        System.out.println("Patients sorted by Sugar Level (Highest First).");
    }
    private static void heapifyMax(List<Patient> a, int n, int i) {
        int largest = i, l = 2 * i + 1, r = 2 * i + 2;
        if (l < n && a.get(l).sugarLevelMgDl > a.get(largest).sugarLevelMgDl) largest = l;
        if (r < n && a.get(r).sugarLevelMgDl > a.get(largest).sugarLevelMgDl) largest = r;
        if (largest != i) {
            Collections.swap(a, i, largest);
            heapifyMax(a, n, largest);
        }
    }

    // 13. Min HeapSort by Weight (Ascending)
    public static void sortPatientsByWeight(List<Patient> list) {
        int n = list.size();
        for (int i = n / 2 - 1; i >= 0; i--) heapifyMin(list, n, i);
        for (int i = n - 1; i >= 0; i--) {
            Collections.swap(list, 0, i);
            heapifyMin(list, i, 0);
        }
        Collections.reverse(list); // Standard MinHeap sort yields descending, reverse for ascending
        System.out.println("Patients sorted by Weight (Lowest First).");
    }
    private static void heapifyMin(List<Patient> a, int n, int i) {
        int smallest = i, l = 2 * i + 1, r = 2 * i + 2;
        if (l < n && a.get(l).weightKg < a.get(smallest).weightKg) smallest = l;
        if (r < n && a.get(r).weightKg < a.get(smallest).weightKg) smallest = r;
        if (smallest != i) {
            Collections.swap(a, i, smallest);
            heapifyMin(a, n, smallest);
        }
    }

    // 14. MergeSort by Name (Alphabetical)
    public static void sortPatientsByName(List<Patient> list) {
        mergeSort(list, 0, list.size() - 1);
        System.out.println("Patients sorted by Name (Alphabetical).");
    }
    private static void mergeSort(List<Patient> a, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSort(a, l, m);
            mergeSort(a, m + 1, r);
            merge(a, l, m, r);
        }
    }
    private static void merge(List<Patient> a, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        List<Patient> L = new ArrayList<>(n1);
        List<Patient> R = new ArrayList<>(n2);
        for (int i = 0; i < n1; ++i) L.add(a.get(l + i));
        for (int j = 0; j < n2; ++j) R.add(a.get(m + 1 + j));
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L.get(i).name.compareToIgnoreCase(R.get(j).name) <= 0) {
                a.set(k, L.get(i)); i++;
            } else {
                a.set(k, R.get(j)); j++;
            }
            k++;
        }
        while (i < n1) { a.set(k, L.get(i)); i++; k++; }
        while (j < n2) { a.set(k, R.get(j)); j++; k++; }
    }

    // 15. CountSort by Age (Ascending)
    public static void sortPatientsByAge(List<Patient> list) {
        int max = 0;
        for (Patient p : list) if (p.age > max) max = p.age;
        int[] count = new int[max + 1];
        for (Patient p : list) count[p.age]++;
        for (int i = 1; i <= max; i++) count[i] += count[i - 1];
        
        Patient[] output = new Patient[list.size()];
        for (int i = list.size() - 1; i >= 0; i--) {
            output[count[list.get(i).age] - 1] = list.get(i);
            count[list.get(i).age]--;
        }
        for (int i = 0; i < list.size(); i++) list.set(i, output[i]);
        System.out.println("Patients sorted by Age (CountSort O(N)).");
    }

    // 16. RadixSort by Phone
    public static void sortPatientsByPhone(List<Patient> list) {
        // Ensure phone numbers are parsed up to 10 chars. Radix on 10 positions.
        for (int pos = 9; pos >= 0; pos--) {
            countSortByDigit(list, pos);
        }
        System.out.println("Patients sorted by Phone Number (RadixSort).");
    }
    private static void countSortByDigit(List<Patient> list, int pos) {
        int[] count = new int[10];
        Patient[] output = new Patient[list.size()];
        for (Patient p : list) {
            int digit = getDigit(p.phone, pos);
            count[digit]++;
        }
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = list.size() - 1; i >= 0; i--) {
            int digit = getDigit(list.get(i).phone, pos);
            output[count[digit] - 1] = list.get(i);
            count[digit]--;
        }
        for (int i = 0; i < list.size(); i++) list.set(i, output[i]);
    }
    private static int getDigit(String phone, int pos) {
        if (phone == null || pos >= phone.length()) return 0;
        char c = phone.charAt(pos);
        if (c >= '0' && c <= '9') return c - '0';
        return 0;
    }
}
