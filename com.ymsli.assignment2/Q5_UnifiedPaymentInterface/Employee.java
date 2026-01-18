public abstract class Employee implements Payable {
    protected String name;
    protected String employeeId;

    public Employee(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public abstract double getPayment();

    public String getName() {
        return name;
    }

    public String getEmployeeId() {
        return employeeId;
    }
}