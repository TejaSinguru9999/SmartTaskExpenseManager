public class User {
    private String username;
    private String password; // Simple demo — in real apps, encrypt this

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }
}
