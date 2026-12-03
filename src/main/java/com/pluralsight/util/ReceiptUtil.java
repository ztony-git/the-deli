package com.pluralsight.util;

import com.pluralsight.models.orders.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptUtil {
    private ReceiptUtil() {}

    public static String makeReceipt(Order order) {
        return order.getDetails() + "\nTotal: $" + order.getTotal() + "\n";
    }

    public static String makeReceiptRaw(Order order) {
        return order.getDetailsRaw() + "\nTotal: $" + order.getTotal() + "\n";
    }

    public static void saveReceipt(Order order) {
        LocalDateTime time = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String file = "receipts/" + time.format(fmt) + ".txt";

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write(makeReceiptRaw(order));
            bw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
