package org.example.userservice.consumer;

import org.example.userservice.entities.UserInfo;
import org.example.userservice.entities.UserInfoDto;
import org.example.userservice.repository.UserRepository;
import org.example.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceConsumer {

    private UserService userService;

    @Autowired
    AuthServiceConsumer(UserService userService) {
        this.userService = userService;
    }

    @KafkaListener(topics = "${spring.kafka.topic-json.name}" , groupId = "${spring.kafka.consumer.group-id}")
    public void listen(UserInfoDto eventData){
        try {
//            UserInfo userInfo = eventData.transformToUserInfo();
            userService.createOrUpdateUser(eventData);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


}
