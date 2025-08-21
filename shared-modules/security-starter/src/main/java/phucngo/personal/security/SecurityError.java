package phucngo.personal.security;


import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SecurityError(
        int status,
        String error,
        String message,
        String path,
        String timestamp
) {}
