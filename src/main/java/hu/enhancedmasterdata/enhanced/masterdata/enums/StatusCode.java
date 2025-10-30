package hu.enhancedmasterdata.enhanced.masterdata.enums;

public enum StatusCode {
    ACTIVE("Aktív"),
    INACTIVE("Inaktív");

    private final String label;

    StatusCode(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
