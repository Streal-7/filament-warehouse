import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class WriteOffFileStorage {
    public static String encode(WriteOff writeOff) {
        return String.format("%s|%s|%s|%s", writeOff.getMaterial(), writeOff.getColor(), writeOff.getGrams(), writeOff.getPricePerKg());
    }

    public static WriteOff decode(String line) {
        String[] fields = line.split("\\|", -1);
        if (fields.length != 4) {
            throw new IllegalArgumentException(
                    "Ожидалось 4 поля записи, получено " + fields.length);
        }
        String material = fields[0];
        String color = fields[1];
        String grams = fields[2];
        String pricePerKg = fields[3];
        return new WriteOff(material, color, Double.parseDouble(grams), Double.parseDouble(pricePerKg));
    }


    public static void saveToFile(Path path, List<WriteOff> writeOffs) throws IOException {
        List<String> lines = new ArrayList<>();
        for (WriteOff writeOff : writeOffs) {
            lines.add(encode(writeOff));
        }
        Files.write(path, lines);
    }

    public static List<WriteOff> loadFromFile(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<WriteOff> writeOffs = new ArrayList<>();
        for (String line : lines) {
            writeOffs.add(decode(line));
        }
        return writeOffs;
    }

}
