package org.example.demo_g3.Services;

import org.example.demo_g3.Entities.User;
import org.example.demo_g3.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;

    public User createUser(User user)
    {
        return userRepo.save(user);
    }
    public User getUserById(Double id)
    {
        return userRepo.findById(id).get();
    }

    public List<User> findAllUsers() {
        return userRepo.findAll();
    }
}
