package com.svalero.bucketlist.controller;

import com.svalero.bucketlist.domain.Wish;
import com.svalero.bucketlist.exception.ErrorDTO;
import com.svalero.bucketlist.exception.WishAlreadyExistsException;
import com.svalero.bucketlist.exception.WishNotFoundException;
import com.svalero.bucketlist.service.WishService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.function.Consumer;

@RestController
public class WishController {

    @Autowired
    private WishService wishService;

    @GetMapping("/wish")
    public ResponseEntity<List<Wish>> getWishes() {
        List<Wish> wishes = wishService.getWishes();
        return new ResponseEntity<>(wishes, HttpStatus.OK);
    };

    @GetMapping("/wish/{wishId}")
    public ResponseEntity<Wish> getWish(@PathVariable long wishId) throws WishNotFoundException {
        Wish wish = wishService.getWish(wishId);
        return new ResponseEntity<>(wish, HttpStatus.OK);
    }

    @PostMapping("/wish")
    public ResponseEntity<Wish> addWish (@Valid @RequestBody Wish wish) throws WishAlreadyExistsException {
        Wish newWish = wishService.addWish(wish);
        return new ResponseEntity<>(newWish, HttpStatus.CREATED);
    }

    @DeleteMapping("/wish/{wishId}")
    public ResponseEntity<Void> deleteWish (@PathVariable long wishId) throws  WishNotFoundException {
        wishService.deleteWish(wishId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/wish/{wishId}")
    public ResponseEntity<Wish> updateWish (@PathVariable long wishId, @Valid @RequestBody Wish wish)
        throws  WishNotFoundException, WishAlreadyExistsException {
        Wish updateWish = wishService.updateWish(wishId, wish);
        return new ResponseEntity<>(updateWish, HttpStatus.OK);
    }

    @ExceptionHandler(WishNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleWishNotFoundException(WishNotFoundException wishNotFoundException) {
        ErrorDTO errorDto = new ErrorDTO();
        errorDto.setErrorCode(404);
        errorDto.setErrorMessage(wishNotFoundException.getMessage());

        return new ResponseEntity<>(errorDto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(WishAlreadyExistsException.class)
    public ResponseEntity<ErrorDTO> handleWishExistsAlreadyException(WishAlreadyExistsException wishAlreadyExistsException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(wishAlreadyExistsException.getMessage());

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
