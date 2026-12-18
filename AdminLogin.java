
public class AdminLogin {

    // Default admin login details for testing
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public static boolean loginAdmin(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        return ADMIN_USERNAME.equals(username)
                && ADMIN_PASSWORD.equals(password);
    }
}
