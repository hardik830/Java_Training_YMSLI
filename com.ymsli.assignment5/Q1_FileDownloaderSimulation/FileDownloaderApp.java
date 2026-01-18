public class FileDownloaderApp {
    public static void main(String[] args) {
        Thread[] threads = new Thread[25];
        for (int i = 1; i <= 25; i++) {
            String fileName = "photo" + i + ".jpg";
            FileDownloader downloader = new FileDownloader(fileName);
            threads[i-1] = new Thread(downloader);
            threads[i-1].setName("Downloader-" + i);
            threads[i-1].start();
        }
       
    }
}