public class ValidateNameAge {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java ValidateNameAge <name> <age>");
            return;
        }

        String name = args[0];
        int age;
        try {
            age = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid age format.");
            return;
        }

        try {
            if (age < 18 || age >= 60) {
                throw new InvalidAgeException("Age must be between 18 and 59");
            }
            System.out.println("Name: " + name + ", Age: " + age);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}