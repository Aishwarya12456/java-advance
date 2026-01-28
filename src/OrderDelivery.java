import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class OrderDelivery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter product name: ");
        String productName = sc.nextLine();
        System.out.print("Enter order date (dd-MM-yyyy): ");
        String orderDateInput = sc.nextLine();
        System.out.print("Enter number of days for delivery: ");
        int deliveryDays = sc.nextInt();
        System.out.print("Enter delivery hour (0-23): ");
        int hour = sc.nextInt();
        System.out.print("Enter delivery minutes (0-59): ");
        int minute = sc.nextInt();

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate orderDate = LocalDate.parse(orderDateInput, dateFormatter);
        LocalDate deliveryDate = orderDate.plusDays(deliveryDays);
        LocalTime deliveryTime = LocalTime.of(hour, minute);
        LocalDateTime deliveryDateTime =
                LocalDateTime.of(deliveryDate, deliveryTime);
        DateTimeFormatter finalFormatter =
                DateTimeFormatter.ofPattern("EEEE, dd-MM-yyyy hh:mm a");

        System.out.println("Your Product "+productName +" will be delivered on:");
        System.out.println(deliveryDateTime.format(finalFormatter));

        sc.close();
    }
}
