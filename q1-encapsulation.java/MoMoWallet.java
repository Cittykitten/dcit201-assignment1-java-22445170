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
    this.phoneNumber = phoneNumber;
    if (pin == null || !pin.matches("\\d{4}")){
        throw new IllegalArgumentException("Use a valid 4-digit pin");
    }
    this.pin = pin;
    if (balance < 0) {
        throw new IllegalArgumentException("Balance cannot be negative");
    }
    this.balance = 0.0;
    this.withdrawnToday = 0.0;
    this.transactionCount = 0;
}

    public boolean deposit (double amount){
        if (amount <= 0){
            throw new IllegalArgumentException("Invalid amount");
        }
        this.balance += amount;
        this.transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin){
        if (pin == null || !pin.equals(this.pin)){
            throw new IllegalArgumentException("Invalid pin");
        }
        if (amount <= 0){
            throw new IllegalArgumentException("Invalid amount");
        }
        if (amount > this.balance){
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance -= amount;
        return true;
    }

    public boolean transfer(double amount, String pin, MoMoWallet recipient){
        if (pin == null || !pin.equals(this.pin)){
            throw new IllegalArgumentException("Invalid pin");
        }
        if (amount <= 0){
            throw new IllegalArgumentException("Invalid amount");
        }
        if (amount > this.balance){
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance -= amount;
        recipient.deposit(amount);
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (pin == null || !pin.equals(this.pin)){
            throw new IllegalArgumentException("Invalid pin");
        }
        if (amount <= 0){
            throw new IllegalArgumentException("Invalid amount");
        }
        if (amount > this.balance){
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance -= amount;
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin){
        if (oldPin == null || !oldPin.equals(this.pin)){
            throw new IllegalArgumentException("Invalid old pin");
        }
        if (newPin == null || !newPin.matches("\\d{4}")){
            throw new IllegalArgumentException("Use a valid 4-digit pin");
        }
        this.pin = newPin;
        return true;
    }
}

String getOwnerName() {
    return ownerName;
}

String getPhoneNumber() {
    return phoneNumber;
}

String getBalance() {
    return String.format("%.2f", balance);
}

String getTransactionCount() {
    return String.valueOf(transactionCount);
}

String getMaskedPhone() {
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
