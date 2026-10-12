package tn.esprit.boukhitcyrine.exception;

import java.time.LocalDateTime;

public record ErreurReponse(
    int status,
    String message,
    LocalDateTime date
) {
}
