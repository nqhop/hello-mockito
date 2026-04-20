package com.april.junit5.hello_mockito.repository;

import com.april.junit5.hello_mockito.entity.User;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
    boolean emailExists(String email);
}