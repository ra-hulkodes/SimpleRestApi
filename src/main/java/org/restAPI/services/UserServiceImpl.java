package org.restAPI.services;

import org.restAPI.model.UserModel;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService{


    private final Map<String, UserModel> userMap = new HashMap<>();
    private final TimeService timeService;

    public UserServiceImpl(TimeService timeService){
        this.timeService = timeService;
        userMap.put("John",new UserModel("John","Wick",666));
        userMap.put("Ana",new UserModel("Ana","De Armas",777));
    }


    public UserModel getUser(String userName){
        return userMap.get(userName);
    }

    public void addUser(UserModel user){
        user.setCreationTime(timeService.getCurrentTimme("Kolkata"));
        userMap.put(user.getFirstName(),user);
    }

    public void deleteUser(String userName){
        userMap.remove(userName);
    }

}
