// Name: Emmanuella Esinam Tegah 
// Student ID: 22445170 
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsBody = "Reminder: DCIT 201 lab submission closes tomorrow at 5:00 PM. "
                + "Please ensure your GitHub repository is public, has no package statements, "
                + "compiles cleanly with javac *.java, and includes your README.";

        service.add(new SmsNotification("0244123456", "Exam timetable is out."));
        service.add(new SmsNotification("0559876543", longSmsBody));
        service.add(new EmailNotification("student@ug.edu.gh", "Lecture slides uploaded to Sakai."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New announcement from CS dept."));
        service.add(new EmailNotification("invalid-email-address", "This should fail validation."));

        System.out.println("=== Sending Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total valid notification cost: GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-28 08:00");

    }
}