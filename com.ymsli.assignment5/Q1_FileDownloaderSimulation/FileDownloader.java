import java.util.Random;

public class FileDownloader implements Runnable {
    private String fileName;

    public FileDownloader(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void run() {
        System.out.println("Starting download: " + fileName);
        try {
            Random rand = new Random();
            int sleepTime = rand.nextInt(301) + 200; // 200-500 ms
            Thread.sleep(sleepTime);
            System.out.println("Completed: " + fileName);
        } catch (InterruptedException e) {
            System.out.println("Download interrupted for: " + fileName);
        }
    }
}