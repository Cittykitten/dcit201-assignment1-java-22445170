// Name: Emmanuella Esinam Tegah
// Student ID: 22445170
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int len = getMessage().length();
        if (len == 0) {
            return 0.0;
        }
        int blocks = (len + 159) / 160;
        return blocks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled for %s to %s", dateTime, getRecipient());
    }
}