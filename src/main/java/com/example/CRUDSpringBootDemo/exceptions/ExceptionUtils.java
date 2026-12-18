package com.example.CRUDSpringBootDemo.exceptions;

/**
 * ExceptionUtils - short helpers to throw (or build) a {@link CRUDException}.
 * <pre>
 *   ExceptionUtils.throwException(CRUDExceptions.EMAIL_ALREADY_EXISTS);
 *   ExceptionUtils.throwExceptionWithData(details, CRUDExceptions.SOMETHING_WENT_WRONG);
 * </pre>
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 17, 2026
 * @version 1.0.0
 */
public final class ExceptionUtils {

    /**
     * Utility class, not meant to be instantiated.
     */
    private ExceptionUtils() {
    }

    /**
     * Throws a {@link CRUDException} for the given error. Never returns normally.
     *
     * @param exception the error from the central list
     * @throws CRUDException always
     */
    public static void throwException(CRUDExceptions exception) {
        throw new CRUDException(exception);
    }

    /**
     * Throws a {@link CRUDExceptionWithData} for the given error. Never returns normally.
     *
     * @param data      the data to return to the client (e.g. a list of validation errors)
     * @param exception the error from the central list
     * @throws CRUDExceptionWithData always
     */
    public static void throwExceptionWithData(Object data, CRUDExceptions exception) {
        throw new CRUDExceptionWithData(data, exception);
    }

    /**
     * Builds (without throwing) a {@link CRUDException}, for use as {@code throw ExceptionUtils.getException(...)}
     * or inside {@code orElseThrow(() -> ...)}.
     *
     * @param exception the error from the central list
     * @return the exception, ready to throw
     */
    public static CRUDException getException(CRUDExceptions exception) {
        return new CRUDException(exception);
    }
}
