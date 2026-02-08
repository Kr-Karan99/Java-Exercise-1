// take list of transactions and apply all fraud rules
// return list of flagged transactions
// mark which rule triggered
import java.util.ArrayList;
import java.util.List;
public class FraudDetector {
    private FraudRules fraudRules;

    public FraudDetector() {
        this.fraudRules = new FraudRules();
    }

    public List<String> detectFraud(List<Transaction> transactions) {
        List<String> flaggedTransactions = new ArrayList<>();

        for (Transaction transaction : transactions) {
            StringBuilder flag = new StringBuilder("Transaction ID: " + transaction.getTransactionId() + " flagged for: ");

            boolean isFlagged = false;

            if (fraudRules.isHighAmount(transaction)) {
                flag.append("High Amount; ");
                isFlagged = true;
            }
            if (fraudRules.isFrequentMerchant(transactions, transaction)) {
                flag.append("Frequent Merchant; ");
                isFlagged = true;
            }
            if (fraudRules.isSuspiciousAmount(transaction)) {
                flag.append("Suspicious Amount; ");
                isFlagged = true;
            }

            if (isFlagged) {
                flaggedTransactions.add(flag.toString());
            }
        }
        return flaggedTransactions;
    }
}
