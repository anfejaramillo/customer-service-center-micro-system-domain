package com.ajaramillo.systemdomain.business;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ajaramillo.systemdomain.business.model.User;
import com.ajaramillo.systemdomain.persistance.UserRepository;
import com.ajaramillo.systemdomain.provide.dto.UserDto;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserDto getUserById(Long userId) {
        Optional<User> result = userRepository.findById(userId);
        if (result.isPresent())
            return UserDto.toDto(result.get());
        else
            return null;
    }

    public List<UserDto> getAllUsers() {
        List<User> result = userRepository.findAll();
        if (result != null) {
            List<UserDto> userDtos = new ArrayList<UserDto>();
            for (User user : result) {
                userDtos.add(UserDto.toDto(user));
            }
            return userDtos;
        } else {
            return new ArrayList<UserDto>();
        }
    }

    public UserDto createUser(UserDto userDto) {
        User user = User.builder()
                .createdAt(LocalDateTime.now())
                .email(userDto.getEmail())
                .name(userDto.getName())
                .role(userDto.getRole())
                .build();
        User result = userRepository.save(user);
        return UserDto.toDto(result);
    }

    public UserDto updateUser(UserDto userDto) {
        Optional<User> result = userRepository.findById(userDto.getId());
        if (!result.isPresent())
            return null;
        User original = result.get();
        original.setRole(userDto.getRole());
        original.setName(userDto.getName());
        User resultUpdate = userRepository.save(original);
        return UserDto.toDto(resultUpdate);
    }
}
