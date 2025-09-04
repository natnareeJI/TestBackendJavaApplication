package com.example.TestBackendJava.services;

import com.example.TestBackendJava.model.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.apache.catalina.realm.UserDatabaseRealm;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserService {
    private List<User> userList;

    public UserService() {
        if (this.userList == null || this.userList.isEmpty()) {
            this.getUserFromJson();
        }
    }
    public List<User> getUser() {
        return this.userList;
    }

    public User getUser(Long id) throws Exception {
        try {
            List<User> userFilter = this.userList.parallelStream().filter(user -> id == user.getId()).collect(Collectors.toList());
            if (userFilter.isEmpty()) {
                throw new Exception();
            } else {
                return userFilter.get(0);
            }
        } catch (Exception e) {
            throw e;
        }
    }
    private void getUserFromJson() {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> mapList = new HashMap<>();
        try {
            File file = new File("../src/main/resources/users.json");
            mapList = mapper.readValue(file, mapList.getClass());
            this.userList = (List<User>) mapList.get("userList");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
