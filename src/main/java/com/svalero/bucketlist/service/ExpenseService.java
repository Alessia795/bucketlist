package com.svalero.bucketlist.service;

import com.svalero.bucketlist.domain.Expense;
import com.svalero.bucketlist.exception.ExpenseNotFoundException;
import com.svalero.bucketlist.repository.ExpenseRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;
    @Autowired
    private ModelMapper modelMapper;

    public List<Expense> getExpense() {
        List<Expense> expenses = expenseRepository.findAll();
        return expenses;
    }

    public Expense getExpense(long expenseId) throws ExpenseNotFoundException {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(ExpenseNotFoundException::new);
        return expense;
    }

    public Expense addExpense(Expense expense)  {
        return expenseRepository.save(expense);
    }

    public void deleteExpense(long expenseId) throws ExpenseNotFoundException {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(ExpenseNotFoundException::new);
        expenseRepository.delete(expense);
    }

    public Expense updateExpense(long expenseId, Expense expense) throws ExpenseNotFoundException {
        Expense oldExpense = expenseRepository.findById(expenseId)
                .orElseThrow(ExpenseNotFoundException::new);
        Expense newExpense = expenseRepository.findByConcept(expense.getConcept());

        modelMapper.map(expense, oldExpense);
        Expense updatedExpense = expenseRepository.save(oldExpense);
        return updatedExpense;

    }
}
