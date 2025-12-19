public class Main {

    public static void main(String[] args) {

        System.out.println("=== Java 2FA Authentication System ===");
        System.out.println("Welcome!");

        // OTP generation
        String otp = OTPService.getOTP();
        System.out.println("Generated OTP: " + otp);

        // Database operations
        UserDAO.createTable();
        User user = new User("Test User", "test@mail.com");
        UserDAO.saveUser(user);
        System.out.println("User saved to database");

        System.out.println("OTP-based login completed.");
    }
}
