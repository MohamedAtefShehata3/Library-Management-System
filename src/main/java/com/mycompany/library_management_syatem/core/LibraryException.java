package com.mycompany.library_management_syatem.core;

/** Business-rule violation (item not available, limit reached, unknown id ...). */
public class LibraryException extends RuntimeException {
    public LibraryException(String message) { super(message); }
}
