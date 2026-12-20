public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin, double balance, double withdrawnToday, int transactionCount) {
    this.ownerName = ownerName;
    if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")){
        throw new IllegalArgumentException("Invalid phone number. Enter a correct phone number");
    }
    // this.phoneNumber = phoneNumber;
    if (pin == null || !pin.matches("\\d{4}")){
        throw new IllegalArgumentException("Use a valid 4-digit pin");
    }
    this.pin = pin;
    if (balance < 0) {
        throw new IllegalArgumentException("Balance cannot be negative");
    }
    this.balance = balance;
    this.withdrawnToday = withdrawnToday;
    this.transactionCount = transactionCount;
}
}
