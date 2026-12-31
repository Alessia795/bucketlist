package com.svalero.bucketlist.service;

import com.svalero.bucketlist.domain.User;
import com.svalero.bucketlist.exception.UserAlreadyExistsException;
import com.svalero.bucketlist.exception.UserNotFoundException;
import com.svalero.bucketlist.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ModelMapper modelMapper;

    public List<User> getUser() {
        List<User> users = userRepository.findAll();
        return users;
    }

    public User getUser(long userId) throws UserNotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        return user;
    }

    public User addUser(User user) throws UserAlreadyExistsException {
        User exitingUser = userRepository.findByUsername(user.getUsername());
        if (exitingUser != null) {
            throw new UserAlreadyExistsException();
        }

        return userRepository.save(user);
    }

    public void deleteUser(long userId) throws UserNotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }

    public User updateUser(long userId, User user) throws UserNotFoundException, UserAlreadyExistsException {
        User oldUser = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        User newUser = userRepository.findByUsername(user.getUsername());
        if (newUser != null && !oldUser.getUsername().equals(user.getUsername())) {
            throw new UserAlreadyExistsException();
        }

        modelMapper.map(user, oldUser);
        User updatedUser = userRepository.save(oldUser);
        return updatedUser;

    }
}
