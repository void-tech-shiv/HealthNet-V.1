import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppointmentScheduler {

    static class Schedule implements Comparable<Schedule> {
        int startTime;
        int finishTime;

        public Schedule(int startTime, int finishTime) {
            this.startTime = startTime;
            this.finishTime = finishTime;
        }

        @Override
        public int compareTo(Schedule other) {
            return Integer.compare(this.finishTime, other.finishTime);
        }

        @Override
        public String toString() {
            return "[" + startTime + " - " + finishTime + "]";
        }
    }

    private static List<Schedule> allSchedules = new ArrayList<>();

    public static void addSchedule(int start, int finish) {
        if (start >= finish) {
            System.out.println("Invalid schedule: Start time must be before finish time.");
            return;
        }
        allSchedules.add(new Schedule(start, finish));
        System.out.println("Schedule added.");
    }

    public static void displaySchedule() {
        if (allSchedules.isEmpty()) {
            System.out.println("No schedules available.");
            return;
        }

        // Sort by finish time for Greedy interval scheduling
        List<Schedule> sortedSchedules = new ArrayList<>(allSchedules);
        Collections.sort(sortedSchedules);

        List<Schedule> scheduled = new ArrayList<>();
        List<Schedule> postponed = new ArrayList<>();

        if (!sortedSchedules.isEmpty()) {
            scheduled.add(sortedSchedules.get(0));
            int lastFinishTime = sortedSchedules.get(0).finishTime;

            for (int i = 1; i < sortedSchedules.size(); i++) {
                if (sortedSchedules.get(i).startTime >= lastFinishTime) {
                    scheduled.add(sortedSchedules.get(i));
                    lastFinishTime = sortedSchedules.get(i).finishTime;
                } else {
                    postponed.add(sortedSchedules.get(i));
                }
            }
        }

        System.out.println("--- Scheduled Appointments ---");
        for (Schedule s : scheduled) {
            System.out.println(s.toString());
        }

        System.out.println("\n--- Postponed Appointments (Conflicts) ---");
        if (postponed.isEmpty()) {
            System.out.println("None.");
        } else {
            for (Schedule s : postponed) {
                System.out.println(s.toString());
            }
        }
    }
}
