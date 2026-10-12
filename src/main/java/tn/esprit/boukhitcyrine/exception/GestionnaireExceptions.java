package tn.esprit.boukhitcyrine.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GestionnaireExceptions {

    // 404 : ressource introuvable (Produit, Client, Commande, Agence, etc.)
    @ExceptionHandler(RessourceIntrouvableException.class)
    public ResponseEntity<ErreurReponse> handleIntrouvable(RessourceIntrouvableException ex) {
        ErreurReponse erreur = new ErreurReponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
    }

    // 400 : données invalides (@Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErreurReponse> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + " : " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        ErreurReponse erreur = new ErreurReponse(
                HttpStatus.BAD_REQUEST.value(),
                message,
                LocalDateTime.now()
        );
        return ResponseEntity.badRequest().body(erreur);
    }

    // 500 : toute autre erreur imprévue
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErreurReponse> handleGenerale(Exception ex) {
        ErreurReponse erreur = new ErreurReponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Une erreur interne est survenue : " + ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erreur);
    }
}
