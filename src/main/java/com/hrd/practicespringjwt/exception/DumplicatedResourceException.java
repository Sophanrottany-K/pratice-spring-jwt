package com.hrd.practicespringjwt.exception;

public class DumplicatedResourceException extends RuntimeException {
    public DumplicatedResourceException(String message) {
        super(message);
    }
}
