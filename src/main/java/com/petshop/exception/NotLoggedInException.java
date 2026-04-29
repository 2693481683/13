package com.petshop.exception;

/**
 * 未登录异常
 */
public class NotLoggedInException extends BusinessException {

    public NotLoggedInException() {
        super("用户未登录");
    }

    public NotLoggedInException(String message) {
        super(message);
    }
}
