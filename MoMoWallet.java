//Dominic Kwabena Afum-Asifu
//22457515
//Q1


public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException(
                    "Phone number must be 10 digits starting with 0."
            );
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException(
                    "PIN must contain exactly 4 digits."
            );
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    public boolean withdraw(double amount, String pin) {

        if (!isValidWithdrawal(amount, pin)) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    private boolean isValidWithdrawal(double amount, String enteredPin) {

        return enteredPin != null
                && this.pin.equals(enteredPin)
                && amount > 0
                && Double.isFinite(amount)
                && amount <= balance
                && withdrawnToday + amount <= DAILY_LIMIT;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            return false;
        }

        if (!isValidWithdrawal(amount, pin)) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        to.balance += amount;

        transactionCount++;
        to.transactionCount++;

        return true;
    }

    public boolean changePin(String oldPin, String newPin) {

        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;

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
        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }

    @Override
    public String toString() {

        return String.format(
                "%s (%s): GHS %.2f",
                ownerName,
                getMaskedPhone(),
                balance
        );
    }
}
