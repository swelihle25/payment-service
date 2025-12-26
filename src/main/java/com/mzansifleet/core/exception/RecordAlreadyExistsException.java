package com.mzansifleet.core.exception;

public class RecordAlreadyExistsException extends RuntimeException {

    /**
     * In 99% of enterprise and Spring apps, custom exceptions extend RuntimeException, because:
     *  - Spring’s transaction and exception handling expect runtime exceptions
     *  - We don’t want to force callers to declare throws RecordAlreadyExistsException everywhere
     *  - Checked exceptions (extends Exception) are for recoverable or external situations (e.g., IO, network)
     *  - Exceptions fall into two main families Exception or RuntimeException
     *    you should almost never extend Throwable directly — that’s too low-level.
     */

    public RecordAlreadyExistsException(String message) {
        super(message);
    }

    public RecordAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}

