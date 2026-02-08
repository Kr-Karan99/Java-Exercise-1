// write a function that returns true if transaction amount is greater than 5000

// detect if same merchant performs more than 3 transactions within 1 hour
// use hashmap merchantId -> list of timestamps
// compare using Duration between LocalDateTime 


// return true if transaction amount equals 9999

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public class FraudRules {
    public boolean isHighAmount(Transaction transaction) {
        return transaction.getAmount() > 5000;
    }

    public boolean isFrequentMerchant(List<Transaction> transactions, Transaction currentTransaction) {
        HashMap<String, List<LocalDateTime>> merchantTransactions = new HashMap<>();

        for (Transaction transaction : transactions) {
            String merchantId = transaction.getMerchantId();
            LocalDateTime timestamp = transaction.getTimestamp();

            merchantTransactions.putIfAbsent(merchantId, new ArrayList<>());
            merchantTransactions.get(merchantId).add(timestamp);
        }

        List<LocalDateTime> timestamps = merchantTransactions.get(currentTransaction.getMerchantId());
        if (timestamps != null) {
            int count = 0;
            for (LocalDateTime timestamp : timestamps) {
                Duration duration = Duration.between(timestamp, currentTransaction.getTimestamp());
                if (duration.toHours() < 1) {
                    count++;
                }
            }
            return count > 3;
        }
        return false;
    }

    public boolean isSuspiciousAmount(Transaction transaction) {
        return transaction.getAmount() == 9999;
    }
}



