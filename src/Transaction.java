// create a transaction model class with fields:
// transactionId, amount, merchantId, timestamp
// include constructor, getters and toString method
// timestamp should use LocalDateTime
import java.time.LocalDateTime;
public class Transaction {
    private String transactionId;
    private double amount;
    private String merchantId;
    private LocalDateTime timestamp;

    public Transaction(String transactionId, double amount, String merchantId, LocalDateTime timestamp) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.merchantId = merchantId;
        this.timestamp = timestamp;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", amount=" + amount +
                ", merchantId='" + merchantId + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
