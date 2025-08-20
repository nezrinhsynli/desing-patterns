package enums;

public enum StatusEnum {

    ACTIVE("Active", 1), INACTIVE("Inactive", 0);

    final String name;
    final int ordinal;

    StatusEnum(String name, int ordinal) {
        this.name = name;
        this.ordinal = ordinal;
    }

}
