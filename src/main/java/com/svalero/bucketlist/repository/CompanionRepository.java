package com.svalero.bucketlist.repository;

import com.svalero.bucketlist.domain.Companion;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanionRepository extends CrudRepository<Companion, Long> {
    List<Companion> findAll();
    Companion findByName(String name);
}
