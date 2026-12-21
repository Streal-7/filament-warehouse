import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class RemovalRecordFileStorage {

    public static String encode(RemovalRecord removalRecord) {
        return String.format("%s|%s|%s|%s|%s", removalRecord.getMaterial(), removalRecord.getColor(), removalRecord.getGrams(), removalRecord.getPricePerKg(), removalRecord.getReason().name());
    }

    public static RemovalRecord decode(String line) {
        String[] fields = line.split("\\|", -1);
        if (fields.length != 5) {
            throw new IllegalArgumentException(
                    "Ожидалось 5 полей записи, получено " + fields.length);
        }
        String material = fields[0];
        String color = fields[1];
        String grams = fields[2];
        String pricePerKg = fields[3];
        String reason = fields[4];
        return new RemovalRecord(material, color, Double.parseDouble(grams), Double.parseDouble(pricePerKg), RemovalReason.valueOf(reason));
    }


    public static void saveToFile(Path path, List<RemovalRecord> removalRecords) throws IOException {
        List<String> lines = new ArrayList<>();
        for (RemovalRecord removalRecord : removalRecords) {
            lines.add(encode(removalRecord));
        }
        Files.write(path, lines);
    }

    public static List<RemovalRecord> loadFromFile(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<RemovalRecord> removalRecords = new ArrayList<>();
        for (String line : lines) {
            removalRecords.add(decode(line));
        }
        return removalRecords;
    }

}
