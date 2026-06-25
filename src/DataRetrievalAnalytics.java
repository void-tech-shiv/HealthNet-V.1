import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class DataRetrievalAnalytics {
    
    static class FenwickTree {
        int[] bit;
        int n;

        public FenwickTree(int n) {
            this.n = n;
            bit = new int[n + 1];
        }

        public void add(int idx, int val) {
            for (++idx; idx <= n; idx += idx & -idx) {
                bit[idx] += val;
            }
        }

        public int query(int idx) {
            int sum = 0;
            for (++idx; idx > 0; idx -= idx & -idx) {
                sum += bit[idx];
            }
            return sum;
        }

        public int query(int l, int r) {
            return query(r) - query(l - 1);
        }
    }

    static class SegmentTree {
        int[] tree;
        int n;
        
        public SegmentTree(int[] arr) {
            n = arr.length;
            tree = new int[2 * n];
            build(arr);
        }
        
        private void build(int[] arr) {
            for (int i = 0; i < n; i++) tree[n + i] = arr[i];
            for (int i = n - 1; i > 0; --i) tree[i] = Math.max(tree[i << 1], tree[i << 1 | 1]);
        }
        
        public int queryMax(int l, int r) {
            int res = 0;
            for (l += n, r += n; l <= r; l >>= 1, r >>= 1) {
                if ((l & 1) == 1) res = Math.max(res, tree[l++]);
                if ((r & 1) == 0) res = Math.max(res, tree[r--]);
            }
            return res;
        }
    }

    private FenwickTree fenwick;
    private SegmentTree segmentTree;
    private int[] dailyAdmissions;
    private List<Date> sortedDates;

    public void initialize(List<Patient> patients) {
        if (patients == null || patients.isEmpty()) return;
        
        SimpleDateFormat sdf1 = new SimpleDateFormat("MM/dd/yyyy");
        SimpleDateFormat sdf2 = new SimpleDateFormat("MM-dd-yyyy");
        
        List<Date> allDates = new ArrayList<>();
        for (Patient p : patients) {
            Date d = parseDate(p.admissionDate, sdf1, sdf2);
            if (d != null) {
                allDates.add(d);
            }
        }
        
        Collections.sort(allDates);
        
        // Map unique dates to indices
        sortedDates = new ArrayList<>();
        Map<Date, Integer> dateCounts = new HashMap<>();
        
        for (Date d : allDates) {
            if (!dateCounts.containsKey(d)) {
                sortedDates.add(d);
            }
            dateCounts.put(d, dateCounts.getOrDefault(d, 0) + 1);
        }
        
        int numDays = sortedDates.size();
        dailyAdmissions = new int[numDays];
        fenwick = new FenwickTree(numDays);
        
        for (int i = 0; i < numDays; i++) {
            int count = dateCounts.get(sortedDates.get(i));
            dailyAdmissions[i] = count;
            fenwick.add(i, count);
        }
        
        segmentTree = new SegmentTree(dailyAdmissions);
        System.out.println("Analytics initialized over " + numDays + " distinct admission days.");
    }

    private Date parseDate(String s, SimpleDateFormat sdf1, SimpleDateFormat sdf2) {
        try {
            if (s != null && s.contains("/")) return sdf1.parse(s);
            else if (s != null) return sdf2.parse(s);
        } catch (ParseException e) {
            // Ignore
        }
        return null;
    }

    public void displayTotalAdmissions(int startDay, int endDay) {
        if (sortedDates == null || sortedDates.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        if (startDay < 0 || endDay >= sortedDates.size() || startDay > endDay) {
            System.out.println("Invalid day range. Valid range: 0 to " + (sortedDates.size() - 1));
            return;
        }
        int total = fenwick.query(startDay, endDay);
        System.out.println("Total admissions between Day " + startDay + " and Day " + endDay + ": " + total);
    }

    public void displayPeakAdmissionDay(int startDay, int endDay) {
        if (sortedDates == null || sortedDates.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        if (startDay < 0 || endDay >= sortedDates.size() || startDay > endDay) {
            System.out.println("Invalid day range. Valid range: 0 to " + (sortedDates.size() - 1));
            return;
        }
        int peak = segmentTree.queryMax(startDay, endDay);
        System.out.println("Peak admissions in a single day between Day " + startDay + " and Day " + endDay + ": " + peak);
    }
}
