package com.petshop.exception;

/**
 * 权限不足异常
 */
public class PermissionDeniedException extends BusinessException {

    public PermissionDeniedException() {
        super("权限不足");
    }

    public PermissionDeniedException(String message) {
        super(message);
    }
}
