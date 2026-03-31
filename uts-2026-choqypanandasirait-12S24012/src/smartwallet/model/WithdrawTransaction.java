
package src.smartwallet.model;

public class WithdrawTransaction extends Transaction {

    public WithdrawTransaction(int id, String username, double amount, double fee, double netAmount, String timestamp, String description) {
        super(id, username, amount, fee, netAmount, timestamp, description);
    }

    public String getType() {
        return "withdraw";
    }

}
