// read a csv file named transactions_sample.csv
// format: transaction_id,amount,merchant_id,timestamp
// convert each row into Transaction object
// return List<Transaction>
// use BufferedReader and handle exceptions
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
public class CSVReader {
    public List<Transaction> readTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        String line;
        String csvSplitBy = ",";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            // Skip header
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                String transactionId = data[0];
                double amount = Double.parseDouble(data[1]);
                String merchantId = data[2];
                LocalDateTime timestamp = LocalDateTime.parse(data[3], formatter);

                Transaction transaction = new Transaction(transactionId, amount, merchantId, timestamp);
                transactions.add(transaction);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}