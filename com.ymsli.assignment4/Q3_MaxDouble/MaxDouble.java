import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MaxDouble {
    public static void main(String[] args) {
        String filename = "data.txt";
        List<Double> values = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    double value = Double.parseDouble(line.trim());
                    values.add(value);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        if (values.isEmpty()) {
            System.out.println("No valid values found.");
        } else {
            double max = Collections.max(values);
            System.out.println("Largest value: " + max);
        }
    }
}