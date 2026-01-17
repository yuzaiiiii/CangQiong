package com.sky.exception;

/**
 * 地址超出配送范围异常
 */
public class AddressOutOfRangeException extends BaseException {

    public AddressOutOfRangeException(String msg) {
        super(msg);
    }

}