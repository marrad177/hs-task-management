package taskmanagement.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import taskmanagement.auth.EmailAlreadyInUseException;
import taskmanagement.management.AccountNotAuthorOrAssigneeException;
import taskmanagement.management.TaskDoesNotExistException;

@ControllerAdvice
public class ControllerExceptionHandler {
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<?> handleConstraintViolationException(ConstraintViolationException ex) {
        return ResponseEntity.badRequest().build();
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> handleEntityNotFoundException(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @ExceptionHandler(EmailAlreadyInUseException.class)
    public ResponseEntity<?> handleEmailAlreadyInUseException(EmailAlreadyInUseException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }

    @ExceptionHandler(TaskDoesNotExistException.class)
    public ResponseEntity<?> handleTaskDoesNotExistException(TaskDoesNotExistException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @ExceptionHandler(AccountNotAuthorOrAssigneeException.class)
    public ResponseEntity<?> handleAccountNotAuthorOrAssigneeException(AccountNotAuthorOrAssigneeException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
}