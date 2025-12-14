package smellyproject;

public class UserEntity extends AbstractEntity {

    private final String username;

    public UserEntity(String username) {
        super("USER-" + System.currentTimeMillis());
        this.username = username;
    }

    protected String getUsername() {
        return username;
    }

    @Override
    public void logAudit(String message) {
        System.out.println("[AUDIT] user=" + username + ", msg=" + message);
    }
}