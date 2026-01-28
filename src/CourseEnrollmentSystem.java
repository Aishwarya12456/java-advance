import java.util.*;

public class CourseEnrollmentSystem {

    public static void main(String[] args) {

        // HashMap<CourseName, List<StudentName>>
        HashMap<String, ArrayList<String>> courseMap = new HashMap<>();
        enrollStudent(courseMap, "Java", "Aishu");
        enrollStudent(courseMap, "Java", "Rahul");
        enrollStudent(courseMap, "Python", "Sneha");
        enrollStudent(courseMap, "Python", "Aishu");
        enrollStudent(courseMap, "Web", "Ravi");
        System.out.println("Students per course:");
        displayCourses(courseMap);
        removeStudent(courseMap, "Java", "Rahul");
        System.out.println("\nAfter removing Rahul from Java:");
        displayCourses(courseMap);
        System.out.println("\nStudent count per course:");
        countStudents(courseMap);
    }
    static void enrollStudent(HashMap<String, ArrayList<String>> map,
                              String course, String student) {

        if (!map.containsKey(course)) {
            map.put(course, new ArrayList<>());
        }
        map.get(course).add(student);
    }
    static void removeStudent(HashMap<String, ArrayList<String>> map,
                              String course, String student) {

        if (map.containsKey(course)) {
            map.get(course).remove(student);
        }
    }
    static void displayCourses(HashMap<String, ArrayList<String>> map) {

        for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
    static void countStudents(HashMap<String, ArrayList<String>> map) {

        for (String course : map.keySet()) {
            System.out.println(course + " : " + map.get(course).size());
        }
    }
}
