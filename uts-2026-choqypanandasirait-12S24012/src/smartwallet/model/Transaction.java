
package src.smartwallet.model;

public abstract class Transaction {

    protected int id;
    protected String username;
    protected double amount;
    protected double fee;
    protected double netAmount;
    protected String timestamp;
    protected String description;

    public Transaction(int id, String username, double amount, double fee, double netAmount, String timestamp, String description) {
        this.id = id;
        this.username = username;
        this.amount = amount;
        this.fee = fee;
        this.netAmount = netAmount;
        this.timestamp = timestamp;
        this.description = description;
    }

    public abstract String getType();

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public double getAmount() {
        return amount;
    }

    public double getFee() {
        return fee;
    }

    public double getNetAmount() {
        return netAmount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getDescription() {
        return description;
    }

}
