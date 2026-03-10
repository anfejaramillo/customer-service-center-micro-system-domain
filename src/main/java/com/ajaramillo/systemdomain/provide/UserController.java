package com.ajaramillo.systemdomain.provide;

import org.springframework.web.bind.annotation.RestController;

import com.ajaramillo.systemdomain.business.MessageService;
import com.ajaramillo.systemdomain.business.UserService;
import com.ajaramillo.systemdomain.provide.dto.MessageDto;
import com.ajaramillo.systemdomain.provide.dto.UserDto;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@RestController
@Log4j2
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private MessageService messageService;

    @RequestMapping(value = "/v1/users/{id}", method = RequestMethod.GET)
    public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long id) {
        try {
            UserDto result = userService.getUserById(id);
            if (result != null)
                return ResponseEntity.status(200).body(result);
            else
                return ResponseEntity.status(200).body(null);
        } catch (Exception e) {
            log.error("Error retrieving tickets", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/users", method = RequestMethod.GET)
    public ResponseEntity<List<UserDto>> getUsers() {
        try {
            List<UserDto> result = userService.getAllUsers();
            if (result != null)
                return ResponseEntity.status(200).body(result);
            else
                return ResponseEntity.status(200).body(null);
        } catch (Exception e) {
            log.error("Error retrieving tickets", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/users/{id}/messages", method = RequestMethod.GET)
    public ResponseEntity<List<MessageDto>> getMessagesByUserId(@PathVariable("id") Long id) {
        try {
            List<MessageDto> result = messageService.getMessagesByUserId(id);
            if (result != null)
                return ResponseEntity.status(200).body(result);
            else
                return ResponseEntity.status(200).body(new ArrayList<MessageDto>());
        } catch (Exception e) {
            log.error("Error retrieving tickets", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/users", method = RequestMethod.POST)
    public ResponseEntity<UserDto> createUser(
            @RequestBody @org.springframework.web.bind.annotation.RequestBody UserDto userDto) {
        try {
            UserDto result = userService.createUser(userDto);
            return ResponseEntity.status(200).body(result);
        } catch (Exception e) {
            log.error("Error creating user: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/users/{id}", method = RequestMethod.PATCH)
    public ResponseEntity<UserDto> createUser(@PathVariable("id") Long id,
            @RequestBody @org.springframework.web.bind.annotation.RequestBody UserDto userDto) {
        try {
            UserDto result = userService.updateUser(userDto);
            return ResponseEntity.status(200).body(result);
        } catch (Exception e) {
            log.error("Error creating user: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
