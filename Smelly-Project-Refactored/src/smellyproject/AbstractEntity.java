package smellyproject;

public abstract class AbstractEntity {

    private final String id;

    protected AbstractEntity(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public abstract void logAudit(String message);
}