package com.user.services;
import com.user.entities.User;
import java.util.List;

public interface UserService {

    User add(User user);

    List<User> get();

    User get(Long id);

}
