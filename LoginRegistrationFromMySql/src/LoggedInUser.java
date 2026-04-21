public class LoggedInUser {

    private static int userId = -1;

    public static void setUser(int id) {
        userId = id;
    }

    public static int getUserId() {
        return userId;
    }

    public static void clear() {
        userId = -1;
    }
}