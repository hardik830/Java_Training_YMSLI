import java.util.ArrayList;

public class EmployeeApp {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new SalariedEmployee("John", "E001", 1000.0));
        employees.add(new HourlyEmployee("Jane", "E002", 20.0, 40.0));
        employees.add(new CommissionEmployee("Jim", "E003", 10.0, 50000.0));

        for (Employee e : employees) {
            System.out.println(e.getName() + " (" + e.getEmployeeId() + "): Weekly Salary = " + e.getPayment());
        }
    }
}