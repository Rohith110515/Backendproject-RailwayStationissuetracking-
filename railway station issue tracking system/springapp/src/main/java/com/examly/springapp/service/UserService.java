package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserService
{
    private final UserRepo repo;

    public UserService(UserRepo repo) {
        this.repo = repo;
    }
    public User createUser(User user)
    {
        return repo.save(user);
    }
    public List<User>getAllUsers()
    {
        return repo.findAll();
    }
    public User getByUserId(Long id)
    {
        return repo.findById(id).orElse(null);
    }
    public User updateUser(Long id,User user)
    {
        user.setUserId(id);
        return repo.save(user);
    }
   public Page<User>getUserByPage(int page,int size)
   {
         Pageable pageable=PageRequest.of(page, size,Sort.by("userId"));
         return repo.findAll(pageable);
   }
   public List<User> getUsersByRole(String role) {
       return repo.findByRole(role);
    }
   public User getUserByEmail(String email) {
       return repo.findByEmail(email).orElse(null);
    }

}
