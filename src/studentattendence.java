
import java.util.*;
public class studentattendence {
    public static void main(String[] args) {
        List<Integer> attendenceList = new ArrayList<>();
        attendenceList.add(1);
        attendenceList.add(2);
        attendenceList.add(3);
        attendenceList.add(1);
        attendenceList.add(8);
        attendenceList.add(6);
        attendenceList.add(2);
        System.out.println("Total entries marked present:" + attendenceList.size());
        Set<Integer> uniqueAttendance = new HashSet<>();
        Set<Integer> duplicateEntries = new HashSet<>();
        for (int rollno : attendenceList) {
            if (!uniqueAttendance.add(rollno)) {
                duplicateEntries.add(rollno);
            }
        }
        System.out.println("Duplicate entries detected: " + duplicateEntries);
        System.out.println("Final unique attendance list:");
        for (int rollNo : uniqueAttendance) {
            System.out.println(rollNo);
        }
    }
}
