package com.sky.exception;

/**
 * 手机号已存在异常
 */
public class PhoneAlreadyExistsException extends BaseException {

    public PhoneAlreadyExistsException(String msg) {
        super(msg);
    }

}