package org.example.service;

import org.example.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<Integer, User> userDB;

    public UserService() {
        userDB = new HashMap<>();
    }

    public User createUser(User userReq) {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public List<User> getAllUsers(){
        List<User> usersResp = new ArrayList<>(userDB.values());
        return usersResp;
    }

    public User getUserById(Integer id){
        return userDB.getOrDefault(id, null);
    }

    public User updateUser(Integer id, User updatedDetails){
        if(userDB.get(id) == null) return null;

        User userToUpdate = userDB.getOrDefault(id, null);

        userToUpdate.setName(updatedDetails.getName());
        userToUpdate.setEmail(updatedDetails.getEmail());
        userToUpdate.setMobile(updatedDetails.getMobile());

        return userToUpdate;
    }

    public boolean deleteUser(Integer id){
        if(userDB.get(id) == null) return false;

        userDB.remove(id);
        return true;
    }
}
