import java.io.*;

public class PerformanceComparison {
    public static void main(String[] args) {
        String sourceFile = "sample.txt";
        String destFile1 = "copy_nonbuffered.txt";
        String destFile2 = "copy_buffered.txt";

        long startTime, endTime;

        try {
            startTime = System.currentTimeMillis();
            copyNonBuffered(sourceFile, destFile1);
            endTime = System.currentTimeMillis();
            long nonBufferedTime = endTime - startTime;
            System.out.println("Without Buffering: " + nonBufferedTime + " ms");

            startTime = System.currentTimeMillis();
            copyBuffered(sourceFile, destFile2);
            endTime = System.currentTimeMillis();
            long bufferedTime = endTime - startTime;
            System.out.println("With Buffering: " + bufferedTime + " ms");

            System.out.println("Performance improved by: " + (nonBufferedTime - bufferedTime) + " ms");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void copyNonBuffered(String source, String dest) throws IOException {
        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(dest)) {

            int byteData;
            while ((byteData = fis.read()) != -1) {
                fos.write(byteData);
            }
        }
    }

    private static void copyBuffered(String source, String dest) throws IOException {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest))) {

            int byteData;
            while ((byteData = bis.read()) != -1) {
                bos.write(byteData);
            }
        }
    }
}