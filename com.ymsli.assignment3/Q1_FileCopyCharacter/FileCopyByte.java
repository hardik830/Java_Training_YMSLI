import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileCopyByte {
    public static void main(String[] args) {
        String sourceFile = "sample.txt";
        String destFile = "copy_byte.txt";

        try (FileInputStream fis = new FileInputStream(sourceFile);
             FileOutputStream fos = new FileOutputStream(destFile)) {

            int byteData;
            while ((byteData = fis.read()) != -1) {
                fos.write(byteData);
            }

            System.out.println("File copied successfully using byte streams.");
            System.out.println("Original file size: " + new java.io.File(sourceFile).length());
            System.out.println("Copied file size: " + new java.io.File(destFile).length());

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}