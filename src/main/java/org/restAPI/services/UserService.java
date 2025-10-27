package org.restAPI.services;

import org.restAPI.model.UserModel;

public interface UserService {
    UserModel getUser(String userName);
    void addUser(UserModel user);
    void deleteUser(String userName);
}
