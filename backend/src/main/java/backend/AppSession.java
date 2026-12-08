package backend;

public class AppSession {
    private String email;
    private String role;

    public AppSession(String email, String role) {
        this.email = email;
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}
