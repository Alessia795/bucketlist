package com.svalero.bucketlist.repository;

import com.svalero.bucketlist.domain.Expense;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends CrudRepository<Expense, Long> {
    List<Expense> findAll();
    Expense findByConcept(String concept);
}
