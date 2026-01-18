public class UserRegistration {
    public static void registerUser(String username, String userCountry) throws InvalidCountryException {
        if (!"India".equals(userCountry)) {
            throw new InvalidCountryException("User registration failed. Country must be India.");
        }
        System.out.println("User registration done successfully for " + username);
    }

    public static void main(String[] args) {
        try {
            registerUser("Raj", "India");
        } catch (InvalidCountryException e) {
            System.out.println(e.getMessage());
        }

        try {
            registerUser("John", "USA");
        } catch (InvalidCountryException e) {
            System.out.println(e.getMessage());
        }
    }
}