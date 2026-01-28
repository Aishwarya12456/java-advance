import java.util.*;

public class DuplicateEmailDetection {

    public static void main(String[] args) {
        HashSet<String> emailSet = new HashSet<>();
        String[] incomingEmails = {
                "aishu@gmail.com",
                "rahul@gmail.com",
                "aishu@gmail.com",
                "sneha@gmail.com",
                "rahul@gmail.com"
        };
        for (String email : incomingEmails) {
            if (emailSet.add(email)) {
                System.out.println("Registered successfully: " + email);
            } else {
                System.out.println("Duplicate email rejected: " + email);
            }
        }
                System.out.println("\nUnique Registered Emails:");
                for (String e : emailSet) {
                    System.out.println(e);
                }
            }

        }

