import java.util.ArrayList;

public class PaymentApp {
    public static void main(String[] args) {
        ArrayList<Payable> payables = new ArrayList<>();

        payables.add(new Invoice("INV001", "Laptop", 2, 50000.0));
        payables.add(new SalariedEmployee("John", "E001", 1000.0));
        payables.add(new HourlyEmployee("Jane", "E002", 20.0, 40.0));
        payables.add(new CommissionEmployee("Jim", "E003", 10.0, 50000.0));

        for (Payable p : payables) {
            if (p instanceof Invoice) {
                Invoice inv = (Invoice) p;
                System.out.println("Invoice " + inv.getInvoiceId() + " for " + inv.getItemDescription() + ": Payment = " + p.getPayment());
            } else if (p instanceof Employee) {
                Employee emp = (Employee) p;
                System.out.println("Employee " + emp.getName() + " (" + emp.getEmployeeId() + "): Payment = " + p.getPayment());
            }
        }
    }
}