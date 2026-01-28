import java.util.*;

public class UniqueVisitorCounter {

    public static void main(String[] args) {
        String[] visits = {
                "192.168.1.1",
                "192.168.1.2",
                "192.168.1.1",
                "192.168.1.3",
                "192.168.1.2",
                "192.168.1.4"
        };

        HashSet<String> uniqueVisitors = new HashSet<>();

        for (String ip : visits) {
            uniqueVisitors.add(ip);
        }

        int totalVisits = visits.length;
        int uniqueCount = uniqueVisitors.size();
        int repeatVisitors = totalVisits - uniqueCount;

        System.out.println("Total visits: " + totalVisits);
        System.out.println("Unique visitors: " + uniqueCount);
        System.out.println("Repeat visitors: " + repeatVisitors);

        System.out.println("\nUnique Visitor IPs:");
        for (String ip : uniqueVisitors) {
            System.out.println(ip);
        }
    }
}
