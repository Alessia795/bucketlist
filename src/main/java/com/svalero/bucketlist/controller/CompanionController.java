package com.svalero.bucketlist.controller;

import com.svalero.bucketlist.domain.Companion;
import com.svalero.bucketlist.exception.*;
import com.svalero.bucketlist.service.CompanionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CompanionController {

    @Autowired
    private CompanionService companionService;

    @GetMapping("/companion")
    public ResponseEntity<List<Companion>> getCompanion() {
        List<Companion> companions = companionService.getCompanion();
        return new ResponseEntity<>(companions, HttpStatus.OK);
    };

    @GetMapping("/companion/{companionId}")
    public ResponseEntity<Companion> getCompanion(@PathVariable long companionId) throws CompanionNotFoundException {
        Companion companion = companionService.getCompanion(companionId);
        return new ResponseEntity<>(companion, HttpStatus.OK);
    }

    @PostMapping("/companion")
    public ResponseEntity<Companion> addCompanion (@Valid @RequestBody Companion companion) throws CompanionAlreadyExistsException {
        Companion newCompanion = companionService.addCompanion(companion);
        return new ResponseEntity<>(newCompanion, HttpStatus.CREATED);
    }

    @DeleteMapping("/companion/{companionId}")
    public ResponseEntity<Void> deleteCompanion (@PathVariable long companionId) throws  CompanionNotFoundException {
        companionService.deleteCompanion(companionId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/companion/{companionId}")
    public ResponseEntity<Companion> updateCompanion (@PathVariable long companionId, @Valid @RequestBody Companion companion)
            throws  CompanionNotFoundException, CompanionAlreadyExistsException {
        Companion updateCompanion = companionService.updateCompanion(companionId, companion);
        return new ResponseEntity<>(updateCompanion, HttpStatus.OK);
    }

    @ExceptionHandler(CompanionNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleCompanionNotFoundException(CompanionNotFoundException companionNotFoundException) {
        ErrorDTO errorDto = new ErrorDTO();
        errorDto.setErrorCode(404);
        errorDto.setErrorMessage(companionNotFoundException.getMessage());

        return new ResponseEntity<>(errorDto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CompanionAlreadyExistsException.class)
    public ResponseEntity<ErrorDTO> handleCompanionExistsAlreadyException(CompanionAlreadyExistsException companionAlreadyExistsException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(companionAlreadyExistsException.getMessage());

        return new ResponseEntity<>(errorDTO, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> hanleMethodArgumentNotValidException(MethodArgumentNotValidException methodArgumentNotValidException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(400);
        errorDTO.setErrorMessage("Input Error");
        methodArgumentNotValidException.getBindingResult().getAllErrors().forEach((error) -> {
            errorDTO.getErrors().put(((FieldError) error).getField(), error.getDefaultMessage());
        });
        return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);
    }
}
