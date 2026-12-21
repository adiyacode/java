package hotel.model;

/** A hotel guest who pays for bookings from a personal balance. */
public class Guest {

    private static final int ADULT_AGE = 18;
    private static final int MAX_AGE = 120;

    private String fullName;
    private int age;
    private double balance;
    private boolean vip;

    public Guest() {
        this.fullName = "Unknown guest";
        this.age = ADULT_AGE;
        this.balance = 0.0;
        this.vip = false;
    }

    public Guest(String fullName, int age, double balance, boolean vip) {
        this();
        this.setFullName(fullName);
        this.setAge(age);
        this.setBalance(balance);
        this.setVip(vip);
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName != null && !fullName.isBlank()) {
            this.fullName = fullName;
        } else {
            System.out.println("Guest name cannot be empty");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= MAX_AGE) {
            this.age = age;
        } else {
            System.out.println("Invalid age: " + age);
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance: " + balance);
        }
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    /** Only adults are allowed to book a room. */
    public boolean isAdult() {
        return age >= ADULT_AGE;
    }

    /** Adds money to the balance. */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit must be positive");
        }
    }

    /** Takes money from the balance. Returns false if the payment is not possible. */
    public boolean pay(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String describe() {
        String status = vip ? "VIP" : "regular";
        return String.format("%s | age %d | balance $%.2f | %s",
                fullName, age, balance, status);
    }
}
