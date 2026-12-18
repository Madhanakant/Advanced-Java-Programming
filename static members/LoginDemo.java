
class User {
    String username;
    int attempts;
    boolean locked;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded!");
    }

    User(String username) {
        this.username = username;
        attempts = 0;
        locked = false;
    }

    static boolean isEligible(User u) {
        return !u.locked && u.attempts < maxAttempts;
    }

    void login(boolean correctPassword) {
        if (!isEligible(this)) {
            System.out.println(username + " Account Locked!");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " Login Successful!");
            attempts = 0;
        } else {
            attempts++;

            System.out.println(username +
                " Incorrect Password: " + attempts);

            if (attempts == maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked!");
            }
        }
    }
}

public class LoginDemo {
    public static void main(String[] args) {
        User u1 = new User("Madhan");
        User u2 = new User("Arun");
        User u3 = new User("Kumar");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(false);
        u2.login(true);

        u3.login(false);

        System.out.println("Madhan Eligible: " +
                User.isEligible(u1));

        System.out.println("Arun Eligible: " +
                User.isEligible(u2));

        System.out.println("Kumar Eligible: " +
                User.isEligible(u3));
    }
}
