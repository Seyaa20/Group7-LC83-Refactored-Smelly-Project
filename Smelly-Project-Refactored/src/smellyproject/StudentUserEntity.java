package smellyproject;

public class StudentUserEntity extends UserEntity {

    public StudentUserEntity(String username) {
        super(username);
    }

    @Override
    public void logAudit(String message) {
        System.out.println("[STUDENT AUDIT? maybe] " + message);
    }
}