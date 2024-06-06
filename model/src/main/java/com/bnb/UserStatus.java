package com.bnb;

public enum UserStatus {
    ACTIVO(0),
    BLOQUEADO(1),
    ELIMINADO(2);

    private final int value;

    UserStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static UserStatus fromValue(int value) {
        for (UserStatus status : UserStatus.values()) {
            if (status.getValue() == value) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid value for UserStatus: " + value);
    }
}
