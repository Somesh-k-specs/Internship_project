package com.ims.dao;

import com.ims.dto.User;

public interface UserDAO {

    boolean register(User user);

    User login(String email, String password);

    User findById(int id);
}
