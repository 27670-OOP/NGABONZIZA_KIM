package _27670.q6;

import java.util.Date;

public class Entity {
    private final int id;
    private final Date createdDate;
    private final Date updatedDate;

    public Entity(int id, Date createdDate, Date updatedDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be greater than 0");
        }
        requireNotNull(createdDate, "createdDate");
        requireNotNull(updatedDate, "updatedDate");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() {
        return id;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    protected static void requireNotNull(Object value, String field) {
        if (value == null) {
            throw new IllegalArgumentException(field + " cannot be null");
        }
    }

    protected static void requireNonBlank(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be blank");
        }
    }

    protected static void requirePattern(String value, String pattern, String message) {
        if (value == null || !value.matches(pattern)) {
            throw new IllegalArgumentException(message);
        }
    }

    @Override
    public String toString() {
        return "Entity{" +
                "id=" + id +
                ", createdDate=" + createdDate +
                ", updatedDate=" + updatedDate +
                '}';
    }
}


