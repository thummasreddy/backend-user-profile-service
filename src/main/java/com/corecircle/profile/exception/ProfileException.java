package com.corecircle.profile.exception;

import lombok.Getter;

@Getter
public class ProfileException extends RuntimeException {
    
    private final String errorCode;

    public ProfileException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
}
