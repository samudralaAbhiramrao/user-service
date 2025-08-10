package org.example.userservice.service;


import org.example.userservice.entities.UserInfo;
import org.example.userservice.entities.UserInfoDto;
import org.example.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserInfoDto createOrUpdateUser(UserInfoDto userInfoDto) {

        Function<UserInfo , UserInfo> updatingUser= (user)->{
            return userRepository.save(user);
        };

        Supplier<UserInfo> createUser = ()->{
            return userRepository.save(userInfoDto.transformToUserInfo());
        };

        UserInfo userInfo = userRepository.findByUserId(userInfoDto.getUserId())
                .map(updatingUser)
                .orElseGet(createUser);

        return UserInfoDto
                .builder()
                .userId(userInfo.getUserId())
                .firstName(userInfo.getFirstName())
                .lastName(userInfo.getLastName())
                .phoneNumber(userInfo.getPhoneNumber())
                .email(userInfo.getEmail())
                .profilePic(userInfo.getProfilePic())
                .build();
    }


    public UserInfoDto getUser(UserInfoDto userInfoDto) throws Exception {
        Optional<UserInfo>  userInfoOptional = userRepository.findByUserId(userInfoDto.getUserId());
        if(userInfoOptional.isEmpty()){
            throw new Exception("User Not Found");
        }
        UserInfo userInfo = userInfoOptional.get();
        return UserInfoDto
                .builder()
                .userId(userInfo.getUserId())
                .firstName(userInfo.getFirstName())
                .lastName(userInfo.getLastName())
                .phoneNumber(userInfo.getPhoneNumber())
                .email(userInfo.getEmail())
                .profilePic(userInfo.getProfilePic())
                .build();
    }


}
