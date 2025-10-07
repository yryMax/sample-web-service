package com.jmendoza.springboot.operator.exception;

public class PrisonUnavaliableException extends Exception {
    static final long serialVersionUID = -3387516993124229949L;

    public PrisonUnavaliableException() {
        super("Prison is not available");
    }
}
