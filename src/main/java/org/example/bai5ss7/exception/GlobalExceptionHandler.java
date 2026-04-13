package org.example.bai5ss7.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalStateException(IllegalStateException ex) {
        String message = extractMessage(ex);
        if (message != null) {
            String normalizedMessage = message.toLowerCase(Locale.ROOT);
            if (normalizedMessage.contains("exceeds maximum size")
                    || normalizedMessage.contains("maximum permitted size")) {
                return redirectToErrorPage("File qu\u00e1 l\u1edbn");
            }
        }

        return redirectToErrorPage("H\u1ec7 th\u1ed1ng g\u1eb7p l\u1ed7i khi x\u1eed l\u00fd upload.");
    }

    private String extractMessage(IllegalStateException ex) {
        if (ex.getMessage() != null) {
            return ex.getMessage();
        }
        if (ex.getCause() != null) {
            return ex.getCause().getMessage();
        }
        return null;
    }

    private String redirectToErrorPage(String message) {
        return "redirect:/file-error.html?message="
                + URLEncoder.encode(message, StandardCharsets.UTF_8);
    }
}
