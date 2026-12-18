package com.example.ProfilesAndYaml;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Primary
@Profile("dev")
public class NotificationServiceImpl implements NotificationService{

    @Override
    public String send(){
        return "notifications";
    }
}
