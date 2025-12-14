package smellyproject;

public class AdminUserEntity extends UserEntity {

    public AdminUserEntity(String username) {
        super(username);
    }

    public void grantAdminPanelAccess() {
        System.out.println("Granting full admin access to " + getUsername());
    }
}