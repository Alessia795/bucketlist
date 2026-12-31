package com.svalero.bucketlist.controller;

import com.svalero.bucketlist.domain.Memory;
import com.svalero.bucketlist.exception.ErrorDTO;
import com.svalero.bucketlist.exception.MemoryAlreadyExistsException;
import com.svalero.bucketlist.exception.MemoryNotFoundException;
import com.svalero.bucketlist.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MemoryController {

    @Autowired
    private MemoryService memoryService;

    @GetMapping("/memory")
    public ResponseEntity<List<Memory>> getMemory() {
        List<Memory> memories = memoryService.getMemory();
        return new ResponseEntity<>(memories, HttpStatus.OK);
    };

    @GetMapping("/memory/{memoryId}")
    public ResponseEntity<Memory> getMemory(@PathVariable long memoryId) throws MemoryNotFoundException {
        Memory memory = memoryService.getMemory(memoryId);
        return new ResponseEntity<>(memory, HttpStatus.OK);
    }

    @PostMapping("/memory")
    public ResponseEntity<Memory> addMemory (@Valid @RequestBody Memory memory) throws MemoryAlreadyExistsException {
        Memory newMemory = memoryService.addMemory(memory);
        return new ResponseEntity<>(newMemory, HttpStatus.CREATED);
    }

    @DeleteMapping("/memory/{memoryId}")
    public ResponseEntity<Void> deleteMemory (@PathVariable long memoryId) throws  MemoryNotFoundException {
        memoryService.deleteMemory(memoryId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/memory/{memoryId}")
    public ResponseEntity<Memory> updateMemory (@PathVariable long memoryId, @Valid @RequestBody Memory memory)
            throws  MemoryNotFoundException, MemoryAlreadyExistsException {
        Memory updateMemory = memoryService.updateMemory(memoryId, memory);
        return new ResponseEntity<>(updateMemory, HttpStatus.OK);
    }

    @ExceptionHandler(MemoryNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleMemoryNotFoundException(MemoryNotFoundException memoryNotFoundException) {
        ErrorDTO errorDto = new ErrorDTO();
        errorDto.setErrorCode(404);
        errorDto.setErrorMessage(memoryNotFoundException.getMessage());

        return new ResponseEntity<>(errorDto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MemoryAlreadyExistsException.class)
    public ResponseEntity<ErrorDTO> handleMemoryExistsAlreadyException(MemoryAlreadyExistsException memoryAlreadyExistsException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(memoryAlreadyExistsException.getMessage());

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
