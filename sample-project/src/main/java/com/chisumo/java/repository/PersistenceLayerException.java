package com.chisumo.java.repository;

public class PersistenceLayerException extends  Exception{

    private static final long serialVersionUID = 1L;

    public PersistenceLayerException(){

    }

    public PersistenceLayerException(String message) {
        super(message);
    }

    public PersistenceLayerException(String message, Throwable cause) {
        super(message, cause);
    }

    public PersistenceLayerException(Throwable cause) {
        super(cause);
    }

    public PersistenceLayerException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
