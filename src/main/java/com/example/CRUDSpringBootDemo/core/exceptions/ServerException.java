package com.example.CRUDSpringBootDemo.core.exceptions;

/**
 * ServerException - base class of every exception this application throws on purpose.
 * Keeping one common parent lets the global handler tell our own errors apart from unexpected ones.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 17, 2026
 * @version 1.0.0
 */
public abstract class ServerException extends RuntimeException {

    /**
     * Creates the exception with a message.
     *
     * @param message the exception message (for our exceptions this is "code:NAME")
     */
    public ServerException(String message) {
        super(message);
    }
}
