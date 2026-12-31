package com.svalero.bucketlist.controller;
import com.svalero.bucketlist.domain.Expense;
import com.svalero.bucketlist.exception.ErrorDTO;
import com.svalero.bucketlist.exception.ExpenseNotFoundException;
import com.svalero.bucketlist.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @GetMapping("/expense")
    public ResponseEntity<List<Expense>> getExpense() {
        List<Expense> expenses = expenseService.getExpense();
        return new ResponseEntity<>(expenses, HttpStatus.OK);
    };

    @GetMapping("/expense/{expenseId}")
    public ResponseEntity<Expense> getExpense(@PathVariable long expenseId) throws ExpenseNotFoundException {
        Expense expense = expenseService.getExpense(expenseId);
        return new ResponseEntity<>(expense, HttpStatus.OK);
    }

    @PostMapping("/expense")
    public ResponseEntity<Expense> addExpense (@Valid @RequestBody Expense expense) {
        Expense newExpense = expenseService.addExpense(expense);
        return new ResponseEntity<>(newExpense, HttpStatus.CREATED);
    }

    @DeleteMapping("/expense/{expenseId}")
    public ResponseEntity<Void> deleteExpense (@PathVariable long expenseId) throws  ExpenseNotFoundException {
        expenseService.deleteExpense(expenseId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/expense/{expenseId}")
    public ResponseEntity<Expense> updateExpense (@PathVariable long expenseId, @Valid @RequestBody Expense expense)
            throws  ExpenseNotFoundException {
        Expense updateExpense = expenseService.updateExpense(expenseId, expense);
        return new ResponseEntity<>(updateExpense, HttpStatus.OK);
    }

    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleExpenseNotFoundException(ExpenseNotFoundException expenseNotFoundException) {
        ErrorDTO errorDto = new ErrorDTO();
        errorDto.setErrorCode(404);
        errorDto.setErrorMessage(expenseNotFoundException.getMessage());

        return new ResponseEntity<>(errorDto, HttpStatus.NOT_FOUND);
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
