package com.tuition.joan_rojas.exception;

import java.time.LocalDateTime;

public record CustomErrorResponse(
        LocalDateTime date,
        String message,
        String path
        ) {
}
