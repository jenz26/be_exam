package com.travelplanner.exception;

import com.travelplanner.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.ArrayList;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.HttpMediaTypeNotSupportedException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse gestisciParametroNonValido(Exception errore) {
        return new ErrorResponse("Il parametro nella richiesta ha un formato non valido.");
    }

    // Conserva lo status degli errori HTTP di Spring (ad esempio 405 e 404).
    @ExceptionHandler({
            HttpRequestMethodNotSupportedException.class,
            NoResourceFoundException.class,
            HttpMediaTypeNotAcceptableException.class
    })
    public ResponseEntity<ErrorResponse> gestisciErroreHttp(org.springframework.web.ErrorResponse risposta) {
        return ResponseEntity.status(risposta.getStatusCode())
                .headers(risposta.getHeaders())
                .body(new ErrorResponse("Richiesta non supportata o risorsa non trovata."));
    }

    @ExceptionHandler({
            LocalitaMeteoNonTrovataException.class,
            ViaggioNonTrovatoException.class,
            DestinazioneNonTrovataException.class,
            TrasportoNonTrovatoException.class,
            AlloggioNonTrovatoException.class,
            EscursioneNonTrovataException.class,
            SpesaNonTrovataException.class
    })
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse gestisciRisorsaNonTrovata(RuntimeException errore) {
        return new ErrorResponse(errore.getMessage());
    }

    @ExceptionHandler({
            ViaggioConDestinazioniException.class,
            ViaggioConAttivitaException.class,
            ViaggioConSpeseException.class,
            EmailGiaRegistrataException.class
    })
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse gestisciConflitto(RuntimeException errore) {
        return new ErrorResponse(errore.getMessage());
    }

    @ExceptionHandler({
            ServizioMeteoException.class,
            CaricamentoFotoException.class
    })
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    public ErrorResponse gestisciServizioEsterno(RuntimeException errore) {
        return new ErrorResponse(errore.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse gestisciErroreInatteso(Exception errore) {
        return new ErrorResponse("Errore interno del server. Riprova piu tardi.");
    }

    @ExceptionHandler(CloudinaryNonConfiguratoException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public ErrorResponse gestisciCloudinaryNonConfigurato(CloudinaryNonConfiguratoException errore) {
        return new ErrorResponse(errore.getMessage());
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    @ResponseStatus(HttpStatus.PAYLOAD_TOO_LARGE)
    public ErrorResponse gestisciFotoTroppoGrande(MaxUploadSizeExceededException errore) {
        return new ErrorResponse("La foto non può superare 2 MB.");
    }

    @ExceptionHandler(MissingServletRequestPartException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse gestisciParteMancante(MissingServletRequestPartException errore) {
        return new ErrorResponse("Manca il file richiesto nel form-data.");
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    @ResponseStatus(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
    public ErrorResponse gestisciTipoContenuto(HttpMediaTypeNotSupportedException errore) {
        return new ErrorResponse("Il formato del corpo della richiesta non è supportato da questo endpoint.");
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorResponse gestisciAccessoNegato(AccessDeniedException errore) {
        return new ErrorResponse(errore.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse gestisciArgomentoNonValido(
            IllegalArgumentException errore) {
        return new ErrorResponse(errore.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse gestisciValidazione(
            MethodArgumentNotValidException errore) {

        List<String> messaggi = new ArrayList<>();

        for (FieldError campo : errore.getBindingResult().getFieldErrors()) {
            messaggi.add(
                    campo.getField() + ": " + campo.getDefaultMessage()
            );
        }

        return new ErrorResponse(String.join("; ", messaggi));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse gestisciCorpoNonLeggibile(
            HttpMessageNotReadableException errore) {
        return new ErrorResponse(
                "Il corpo della richiesta è mancante oppure contiene JSON o valori non validi."
        );
    }

    @ExceptionHandler(CredenzialiNonValideException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse gestisciCredenzialiNonValide(
            CredenzialiNonValideException errore) {
        return new ErrorResponse(errore.getMessage());
    }
}
