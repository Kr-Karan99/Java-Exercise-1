// write flagged transactions to fraud_report.txt
// also print them to console
// format output clearly

// print total transactions
// print flagged transactions count
// print fraud percentage

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
public class ReportWriter {
    public void writeReport(List<String> flaggedTransactions, int totalTransactions) {
        String reportFile = "fraud_report.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(reportFile))) {
            writer.write("Fraud Detection Report\n");
            writer.write("=====================\n");
            writer.write("Total Transactions: " + totalTransactions + "\n");
            writer.write("Flagged Transactions: " + flaggedTransactions.size() + "\n");
            double fraudPercentage = (double) flaggedTransactions.size() / totalTransactions * 100;
            writer.write(String.format("Fraud Percentage: %.2f%%\n", fraudPercentage));
            writer.write("\nFlagged Transactions Details:\n");
            for (String flag : flaggedTransactions) {
                writer.write(flag + "\n");
                System.out.println(flag);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}