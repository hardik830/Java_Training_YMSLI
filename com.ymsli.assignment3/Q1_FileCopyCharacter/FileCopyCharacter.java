import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCopyCharacter {
    public static void main(String[] args) {
        String sourceFile = "sample.txt";
        String destFile = "copy_char.txt";

        try (FileReader fr = new FileReader(sourceFile);
             FileWriter fw = new FileWriter(destFile)) {

            int ch;
            while ((ch = fr.read()) != -1) {
                fw.write(ch);
            }

            System.out.println("File copied successfully using character streams.");
            System.out.println("Original file size: " + new java.io.File(sourceFile).length());
            System.out.println("Copied file size: " + new java.io.File(destFile).length());

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}