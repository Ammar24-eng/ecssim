import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import university.Staff;

public class StaffReader {
    public static List<Staff> readStaffFile(String filePath) throws IOException {
        List<Staff> staffList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\s*\\(\\s*|\\s*\\)\\s*");
                if (parts.length == 2) {
                    String name = parts[0];
                    int skill = Integer.parseInt(parts[1]);
                    staffList.add(new Staff(name, skill));
                } else {
                    throw new IOException("Invalid format in staff configuration file.");
                }
            }
        }

        return staffList;
    }
}
