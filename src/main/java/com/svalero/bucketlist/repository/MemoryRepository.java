package com.svalero.bucketlist.repository;

import com.svalero.bucketlist.domain.Memory;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemoryRepository extends CrudRepository<Memory, Long> {
    List<Memory> findAll();
    Memory findByNote(String memory);
}
