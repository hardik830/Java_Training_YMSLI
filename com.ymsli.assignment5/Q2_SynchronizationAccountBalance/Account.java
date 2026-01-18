public class Account {
    private double balance;

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

   
    public synchronized void addAmount(double amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() + " added " + amount + ", balance: " + balance);
    }

    public synchronized void subtractAmount(double amount) {
        balance -= amount;
        System.out.println(Thread.currentThread().getName() + " subtracted " + amount + ", balance: " + balance);
    }

    // Option 2: Block-level synchronization (commented out, but equivalent)
    // public void addAmount(double amount) {
    //     synchronized(this) {
    //         balance += amount;
    //         System.out.println(Thread.currentThread().getName() + " added " + amount + ", balance: " + balance);
    //     }
    // }
    // public void subtractAmount(double amount) {
    //     synchronized(this) {
    //         balance -= amount;
    //         System.out.println(Thread.currentThread().getName() + " subtracted " + amount + ", balance: " + balance);
    //     }
    // }

    public double getBalance() {
        return balance;
    }
}