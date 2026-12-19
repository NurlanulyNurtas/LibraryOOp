package library;

public final class LibraryMember {
    private int id;
    private String name;
    private boolean active;

    public LibraryMember() {
        this(0, "Unknown", false);
    }

    public LibraryMember(int id, String name, boolean active) {
        this.setId(id);
        this.setName(name);
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Member ID must not be negative.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean canBorrow() {
        return active && id > 0;
    }

    public boolean activate() {
        if (active || id == 0) {
            return false;
        }
        this.active = true;
        return true;
    }

    public boolean deactivate() {
        if (!active) {
            return false;
        }
        this.active = false;
        return true;
    }
}
