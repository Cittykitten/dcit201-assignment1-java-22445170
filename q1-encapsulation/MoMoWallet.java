// Name: Emmanuella Esinam Tegah
// Student ID: 22445170
// Question 1: Encapsulation

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this(ownerName, phoneNumber, pin, 0.0, 0.0, 0);
    }

    public MoMoWallet(String ownerName, String phoneNumber, String pin,
                      double balance, double withdrawnToday, int transactionCount) {
        this.ownerName = ownerName;
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number. Enter a correct phone number");
        }
        this.phoneNumber = phoneNumber;

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Use a valid 4-digit pin");
        }
        this.pin = pin;

        if (balance < 0 || withdrawnToday < 0 || transactionCount < 0) {
            throw new IllegalArgumentException("Numeric wallet fields cannot be negative");
        }
        this.balance = balance;
        this.withdrawnToday = withdrawnToday;
        this.transactionCount = transactionCount;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        this.balance += amount;
        this.transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        validatePinAndAmount(amount, pin);
        if (this.withdrawnToday + amount > DAILY_LIMIT) {
            throw new IllegalArgumentException("Daily withdrawal limit exceeded");
        }
        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount++;
        return true;
    }

    public boolean transfer(double amount, String pin, MoMoWallet recipient) {
        if (recipient == null) {
            throw new IllegalArgumentException("Recipient wallet cannot be null");
        }
        validatePinAndAmount(amount, pin);
        if (this.withdrawnToday + amount > DAILY_LIMIT) {
            throw new IllegalArgumentException("Daily transfer/withdrawal limit exceeded");
        }
        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount++;
        recipient.deposit(amount);
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        return transfer(amount, pin, to);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !oldPin.equals(this.pin)) {
            throw new IllegalArgumentException("Invalid old pin");
        }
        if (newPin == null || !newPin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Use a valid 4-digit pin");
        }
        this.pin = newPin;
        return true;
    }

    private void validatePinAndAmount(double amount, String pin) {
        if (pin == null || !pin.equals(this.pin)) {
            throw new IllegalArgumentException("Invalid pin");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getBalance() {
        return String.format("%.2f", balance);
    }

    public String getTransactionCount() {
        return String.valueOf(transactionCount);
    }

    public String getMaskedPhone() {
        return phoneNumber.replaceAll("\\d(?=\\d{4})", "*");
    }

    @Override
    public String toString() {
        return "MoMoWallet{" +
                "ownerName='" + ownerName + '\'' +
                ", phoneNumber='" + getMaskedPhone() + '\'' +
                ", balance=" + String.format("%.2f", balance) +
                ", transactionCount=" + transactionCount +
                '}';
    }
}