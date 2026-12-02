package CheckpointFoodHall.Services;

import CheckpointFoodHall.Models.Receipt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {

    private final ReceiptPrinter receiptPrinter =
            new ReceiptPrinter();

    private final Path receiptDirectory =
            Path.of("receipts");

    public Path saveReceipt(Receipt receipt) throws IOException {

        Files.createDirectories(receiptDirectory);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

        String timestamp =
                receipt.getTransactionDate().format(formatter);

        String fileName = timestamp + "_"
                + receipt.getReceiptId() + ".txt";

        Path filePath = receiptDirectory.resolve(fileName);

        Files.writeString(
                filePath,
                receiptPrinter.formatReceipt(receipt)
        );

        return filePath;
    }
}