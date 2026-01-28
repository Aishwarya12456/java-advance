import java.util.*;
public class EmployeeDirectory {
    public EmployeeDirectory(HashMap<Integer, String> employees) {
    }

    public static void main(String[] args) {
    HashMap<Integer,String>employees=new HashMap<>();
    employees.put(101,"x");
    employees.put(102,"y");
    employees.put(103,"z");
    System.out.println("Employees after adding:");
    new EmployeeDirectory(employees);
    int searchId=102;
    if(employees.containsKey(searchId)){
        System.out.println("\nEmployee found:" + searchId + "->" + employees.get(searchId));
    }else

    {
        System.out.println("\nemployee not found with Id:" + searchId);
    }
    int updateId=101;
    if(employees.containsKey(updateId)){
        employees.put(updateId,"x");
        System.out.println("\nemployee update sucessfully.");
    }
    int deleteId=101;
    employees.remove(deleteId);
    System.out.println("\n final employee Directory:");
    displayEmployees(employees);
}
public static void displayEmployees(HashMap<Integer,String>map){
    for (Map.Entry<Integer,String>entry:map.entrySet()) {
        System.out.println("Id:" + entry.getKey() + " name:" + entry.getValue());
    }
    }
}
