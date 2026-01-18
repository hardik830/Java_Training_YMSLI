public class AccountDemo {
    public static void main(String[] args) throws InterruptedException {
        Account account = new Account(10000);

        Thread bankThread = new Thread(new Bank(account));
        bankThread.setName("Bank");

        Thread companyThread = new Thread(new Company(account));
        companyThread.setName("Company");

        bankThread.start();
        companyThread.start();

        bankThread.join();
        companyThread.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}