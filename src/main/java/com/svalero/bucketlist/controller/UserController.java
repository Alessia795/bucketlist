package com.svalero.bucketlist.controller;

import com.svalero.bucketlist.domain.User;
import com.svalero.bucketlist.exception.ErrorDTO;
import com.svalero.bucketlist.exception.UserAlreadyExistsException;
import com.svalero.bucketlist.exception.UserNotFoundException;
import com.svalero.bucketlist.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/user")
    public ResponseEntity<List<User>> getUser() {
        List<User> users = userService.getUser();
        return new ResponseEntity<>(users, HttpStatus.OK);
    };

    @GetMapping("/user/{userId}")
    public ResponseEntity<User> getUser(@PathVariable long userId) throws UserNotFoundException {
        User user = userService.getUser(userId);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PostMapping("/user")
    public ResponseEntity<User> addUser (@Valid @RequestBody User user) throws UserAlreadyExistsException {
        User newUser = userService.addUser(user);
        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteUser (@PathVariable long userId) throws  UserNotFoundException {
        userService.deleteUser(userId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/user/{userId}")
    public ResponseEntity<User> updateUser (@PathVariable long userId, @Valid @RequestBody User user)
            throws  UserNotFoundException, UserAlreadyExistsException {
        User updateUser = userService.updateUser(userId, user);
        return new ResponseEntity<>(updateUser, HttpStatus.OK);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleUserNotFoundException(UserNotFoundException userNotFoundException) {
        ErrorDTO errorDto = new ErrorDTO();
        errorDto.setErrorCode(404);
        errorDto.setErrorMessage(userNotFoundException.getMessage());

        return new ResponseEntity<>(errorDto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErrorDTO> handleUserExistsAlreadyException(UserAlreadyExistsException userAlreadyExistsException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(userAlreadyExistsException.getMessage());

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
