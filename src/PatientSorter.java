import java.util.List;

public class PatientSorter {
    public static void quicksort(List<Patient> a, int first, int last) {
        int i, j, p;
        Patient c;
        if (first < last) {
            i = first;
            p = first;
            j = last;
            while (i < j) {
                while (a.get(i).age <= a.get(p).age && i < last)
                    i++;
                while (a.get(j).age > a.get(p).age)
                    j--;
                if (i < j) {
                    c = a.get(i);
                    a.set(i, a.get(j));
                    a.set(j, c);
                }
            }
            c = a.get(j);
            a.set(j, a.get(p));
            a.set(p, c);
            quicksort(a, first, j - 1);
            quicksort(a, j + 1, last);
        }
    }
}
