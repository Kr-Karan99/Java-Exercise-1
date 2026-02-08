// main program flow:
// read csv
// detect fraud
// generate report
// print summary
import java.util.List;
public class Main {
    public static void main(String[] args) {
        String filePath = "transactions_sample.csv";
        CSVReader csvReader = new CSVReader();
        List<Transaction> transactions = csvReader.readTransactions(filePath);

        FraudDetector fraudDetector = new FraudDetector();
        List<String> flaggedTransactions = fraudDetector.detectFraud(transactions);

        ReportWriter reportWriter = new ReportWriter();
        reportWriter.writeReport(flaggedTransactions, transactions.size());
    }
}