package enums;

public final class StatusClass {

    private final String name;
    private final int ordinal;

    public static final StatusClass ACTIVE = new StatusClass("Active", 1);
    public static final StatusClass INACTIVE = new StatusClass("Inactive", 0);

    private StatusClass(String name, int ordinal) {
        this.name = name;
        this.ordinal = ordinal;
    }

    public String getName() {
        return this.name;
    }

    public int getOrdinal() {
        return this.ordinal;
    }

}
