package org.example.basicauth.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GlobalResponse<T> {

    private Boolean success;
    private String message;
    private ErrorData error;
    private T data;


    public static <T> GlobalResponse<T> success(T data) {
        return GlobalResponse.<T>builder()
                .success(true)
                .data(data)
                .build();
    }

    public static <T> GlobalResponse<T> error(ErrorData error) {
        return GlobalResponse.<T>builder()
                .success(false)
                .error(error)
                .build();
    }

    public static <T> GlobalResponse<T> success(String message) {
        return GlobalResponse.<T>builder()
                .success(true)
                .message(message)
                .build();
    }

    public static <T> GlobalResponse<T> success(String message, T data) {
        return GlobalResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> GlobalResponse<T> error(String message, ErrorData error) {
        return GlobalResponse.<T>builder()
                .success(false)
                .message(message)
                .error(error)
                .build();
    }

    public static <T> GlobalResponse<T> error(String message, Integer code) {
        return GlobalResponse.<T>builder()
                .success(false)
                .message(message)
                .error(ErrorData.of(code, message))
                .build();
    }

}
