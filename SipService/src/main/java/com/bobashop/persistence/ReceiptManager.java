package com.bobashop.persistence;

import com.bobashop.models.Order;
import com.bobashop.models.Product;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {
    private static final String RECEIPT_DIR = "receipts";

    private String formatReceipt(Order order) {
        StringBuilder receipt = new StringBuilder();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

        receipt.append("                   SipService\n");
        receipt.append("       At your service, one sip at a time\n");
        receipt.append("=".repeat(50)).append("\n");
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
        receipt.append("=".repeat(50)).append("\n");
        receipt.append(String.format("%-38s%10s","TOTAL: ", "$" + order.getTotal()));

        return receipt.toString();
    }

    public void saveReceipt(Order order) throws IOException {
        File receiptFolder = new File(RECEIPT_DIR);

        if (!receiptFolder.exists()){
            if (!receiptFolder.mkdirs()){
                throw new IOException("Unable to create receipts directory.");
            }
        }

        if (!receiptFolder.isDirectory()){
            throw new IOException("Receipt destination is not a directory.");
        }

        DateTimeFormatter fileNameFormatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = order.getDateTime().format(fileNameFormatter) + ".txt";

        File receiptFile = new File(receiptFolder, fileName);
        String receiptContent = formatReceipt(order);

        if (!receiptFile.createNewFile()){
            throw new IOException("A receipt with this filename already exists.");
        }

    try(FileWriter writer = new FileWriter(receiptFile)){
        writer.write(receiptContent);

    }catch (IOException ex){
        if(!receiptFile.delete()){
            System.out.println("File unable to be deleted.");
        }
        throw ex;
    }
    }



}
