package _27670.q3;

import java.util.Date;

public class Entity {
    private final int id;
    private final Date createdDate;
    private final Date updatedDate;

    public Entity(int id, Date createdDate, Date updatedDate) {
        if (id <= 0) {
            throw new TaxDataException("id must be greater than 0");
        }
        validateNotNull(createdDate, "createdDate");
        validateNotNull(updatedDate, "updatedDate");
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

    protected static void validateNotNull(Object value, String field) {
        if (value == null) {
            throw new TaxDataException(field + " cannot be null");
        }
    }

    protected static void validateNonBlank(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new TaxDataException(field + " cannot be blank");
        }
    }

    protected static void validatePattern(String value, String pattern, String message) {
        if (value == null || !value.matches(pattern)) {
            throw new TaxDataException(message);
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


