package org.example.basicauth.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorData {

    private Integer code;
    private Object message;

    public static ErrorData of(Integer code, String message) {
        return ErrorData.builder()
                .code(code)
                .message(message)
                .build();
    }

    public static ErrorData of(Integer code, Map<String, String> message) {
        return ErrorData.builder()
                .code(code)
                .message(message)
                .build();
    }
}
