package org.example.basicauth.exceptions;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class CustomException extends Exception {

    public CustomException(final String message) {
        super(message);
    }

}
