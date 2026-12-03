
class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String result = "";

        if (has(current, ENTER))
            result += "ENTER|";

        if (has(current, LOCK))
            result += "LOCK|";

        if (has(current, GUEST))
            result += "GUEST|";

        if (has(current, FREEZE))
            result += "FREEZE|";

        if (result.isEmpty())
            return "No permissions";

        return result.substring(0, result.length() - 1);
    }
}

public class Main {
    public static void main(String[] args) {

        int current = 0;

        System.out.println("Initial: " + Permissions.describe(current));

        current = Permissions.grant(current, Permissions.ENTER);
        System.out.println("Grant ENTER: " + Permissions.describe(current));

        current = Permissions.grant(current, Permissions.GUEST);
        System.out.println("Grant GUEST: " + Permissions.describe(current));

        current = Permissions.toggle(current, Permissions.LOCK);
        System.out.println("Toggle LOCK: " + Permissions.describe(current));

        current = Permissions.revoke(current, Permissions.ENTER);
        System.out.println("Revoke ENTER: " + Permissions.describe(current));
    }
}
