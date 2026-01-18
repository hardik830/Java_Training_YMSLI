import java.io.*;

public class SerializationDemo {
    public static void main(String[] args) {
        String filename = "employee.ser";

        Address address = new Address("New York", "NY", "USA");
        Employee emp = new Employee(101, "John Doe", address, 50000.0);

        System.out.println("Original Employee:");
        emp.display();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(emp);
            System.out.println("\nEmployee serialized successfully.");
        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Employee deserializedEmp = (Employee) ois.readObject();
            System.out.println("\nDeserialized Employee:");
            deserializedEmp.display();
            System.out.println("Note: Salary is transient, so it shows default value 0.0");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }
    }
}