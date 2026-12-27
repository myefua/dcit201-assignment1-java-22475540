//Name: Priscilla Efua Nkrumah
//Student ID: 22475540
//Question 1: Encapsulation

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;
    private final String phoneNumber;
    private String ownerName;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // remembet to add illegal exception
        // momo pin should be 4 and phone number should start from 0
        //ignore 234, number shouild be 10
        if (phoneNumber == null || phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Invalid phone number please");
        }
        // checking if pin is 4 characters
        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("This is an invalid PIN!!");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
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
        // keep first 3 and last 3 digits, mask middle
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }
// should reject amounts less than and equal to 0
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        transactionCount = transactionCount + 1;
        return true;
    }
    public boolean withdraw(double amount, String pin) {
        if (pin == null || !this.pin.equals(pin)) {
            return false;
    }
        if (amount <= 0 || amount > balance) {
            return false;
    }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
     }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount = transactionCount + 1;
        return true;
    }
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!this.withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }
//remember to explain why no getters for the PIN 
    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
    }
        if (newPin == null || newPin.length() != 4) {
            return false;
        }
        this.pin = newPin;
        return true;
    }


//n.b two decimal places
    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}