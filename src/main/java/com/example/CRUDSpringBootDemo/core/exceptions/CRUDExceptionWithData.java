package com.example.CRUDSpringBootDemo.core.exceptions;

import lombok.Getter;

/**
 * CRUDExceptionWithData - a {@link CRUDException} that also carries data for the client,
 * for example the list of every failed validation.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 17, 2026
 * @version 1.0.0
 */
@Getter
public class CRUDExceptionWithData extends CRUDException {

    private final transient Object data;

    /**
     * Creates the exception with data.
     *
     * @param data  the data to return in the response "data" field
     * @param error the error from the central list
     */
    public CRUDExceptionWithData(Object data, CRUDExceptions error) {
        super(error);
        this.data = data;
    }
}
