package com.example.SpringBoot_rest_HW.repository;

import com.example.SpringBoot_rest_HW.enums.Authorities;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
@Repository
public class UserRepository {
    HashMap<String, List<Authorities>> map = new HashMap<>();

    public List<Authorities> getUserAuthorities(String user, String password) {
        return map.get(user + password);
    }
}
