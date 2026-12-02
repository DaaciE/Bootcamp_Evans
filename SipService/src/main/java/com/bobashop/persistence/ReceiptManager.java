package com.bobashop.persistence;

import com.bobashop.models.Order;
import com.bobashop.models.Product;

import java.io.FileWriter;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {
    private static final String RECEIPT_DIR = "receipts";

    private String formatReceipt(Order order) {
        StringBuilder receipt = new StringBuilder();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

        receipt.append("                   SipService\n");
        receipt.append("       At your service, one sip at a time\n");
        receipt.append("=".repeat(48)).append("\n");
        receipt.append("Customer: " + order.getCustomerName());
        receipt.append("\nDate: " + order.getDateTime().format(dateFormatter));
        receipt.append("\nTime: " + order.getDateTime().format(timeFormatter) + "\n\n");

        for (Product receiptProduct : order.getProducts()) {
            receipt.append(String.format("%-38s%10s%n",
                    receiptProduct.getName(), "$" + receiptProduct.getPrice()));

            String details = receiptProduct.getDetails();
            int nameLength = receiptProduct.getName().length();
            details = details.substring(nameLength);

            details = details.strip();

            if (!details.isEmpty()){
                receipt.append(details).append("\n");
                receipt.append("\n");
            }
        }
        receipt.append("=".repeat(48)).append("\n");
        receipt.append(String.format("%-38s%10s","TOTAL: ", "$" + order.getTotal()));

        return receipt.toString();
    }

    public void saveReceipt(Order order){
        FileWriter fileWriter = new FileWriter();

    }


}
