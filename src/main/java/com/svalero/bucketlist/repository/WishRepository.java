package com.svalero.bucketlist.repository;

import com.svalero.bucketlist.domain.Wish;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WishRepository extends CrudRepository<Wish, Long> {

    List<Wish> findAll();
    Wish findByName(String name);
}

