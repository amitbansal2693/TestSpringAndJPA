package com.example.demo.service;

import com.example.demo.model.Address;
import com.example.demo.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public User getUserDetails() {
        return new User() {
            @Override
            public String getName() {
                return "Rahul";
            }

            @Override
            public Address getAddress() {
                return new Address() {
                    @Override
                    public String getCity() {
                        return "Mumbai";
                    }

                    @Override
                    public String getZip() {
                        return "400001";
                    }
                };
            }
        };
    }
}
