package com.saucedemo.exceptions;
public class FrameworkException extends RuntimeException {
    public FrameworkException(String msg){super(msg);}
    public FrameworkException(String msg,Throwable t){super(msg,t);}
}
