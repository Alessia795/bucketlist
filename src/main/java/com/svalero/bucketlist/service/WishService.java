package com.svalero.bucketlist.service;

import com.svalero.bucketlist.domain.Wish;
import com.svalero.bucketlist.exception.WishAlreadyExistsException;
import com.svalero.bucketlist.exception.WishNotFoundException;
import com.svalero.bucketlist.repository.WishRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishService {

    @Autowired
    private WishRepository wishRepository;
    @Autowired
    private ModelMapper modelMapper;

    public List<Wish> getWishes() {
        List<Wish> wishes = wishRepository.findAll();
        return wishes;
    }

    public Wish getWish(long wishId) throws WishNotFoundException {
        Wish wish = wishRepository.findById(wishId)
                .orElseThrow(WishNotFoundException::new);
        return wish;
    }

    public Wish addWish(Wish wish) throws WishAlreadyExistsException {
        Wish exitingWish = wishRepository.findByName(wish.getName());
        if (exitingWish != null) {
            throw new WishAlreadyExistsException();
        }

        return wishRepository.save(wish);
    }

    public void deleteWish(long wishId) throws WishNotFoundException {
        Wish wish = wishRepository.findById(wishId)
                .orElseThrow(WishNotFoundException::new);
        wishRepository.delete(wish);
    }

    public Wish updateWish(long wishId, Wish wish) throws WishNotFoundException, WishAlreadyExistsException {
        Wish oldWish = wishRepository.findById(wishId)
                .orElseThrow(WishNotFoundException::new);
        Wish newWish = wishRepository.findByName(wish.getName());
        if (newWish != null && !oldWish.getName().equals(wish.getName())) {
            throw new WishAlreadyExistsException();
        }

        modelMapper.map(wish, oldWish);
        Wish updatedWish = wishRepository.save(oldWish);
        return updatedWish;


    }

}
