package com.example.ProfilesAndYaml;


import org.springframework.stereotype.Service;

@Service
public class DummyNotificationServiceImpl implements NotificationService{
    @Override
    public String send(){
        return "here is a dummy notification";
    }
}
