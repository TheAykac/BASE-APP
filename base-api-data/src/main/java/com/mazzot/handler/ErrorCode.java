package com.mazzot.handler;

public enum ErrorCode {

    ERROR_CODE_SERVICE(1);

    private final int value;

    ErrorCode(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
