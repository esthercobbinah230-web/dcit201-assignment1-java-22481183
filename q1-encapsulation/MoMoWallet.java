// Esther Ewurama Cobbinah | Student ID: 22481183 | Question 1
import java.util.Locale;

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!pin.equals(enteredPin) || !isValidAmount(amount)
                || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String enteredPin) {
        if (to == null || to == this) {
            return false;
        }

        double previousWithdrawnToday = withdrawnToday;
        int previousTransactionCount = transactionCount;
        if (!withdraw(amount, enteredPin)) {
            return false;
        }
        if (to.deposit(amount)) {
            return true;
        }

        balance += amount;
        withdrawnToday = previousWithdrawnToday;
        transactionCount = previousTransactionCount;
        return false;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    private static boolean isValidPin(String value) {
        return value != null && value.matches("[0-9]{4}");
    }

    private static boolean isValidAmount(double amount) {
        return amount > 0.0 && !Double.isNaN(amount) && !Double.isInfinite(amount);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}