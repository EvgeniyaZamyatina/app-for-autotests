package com.application.app_for_autotests.controller;

import com.application.app_for_autotests.model.ApiResponse;
import com.application.app_for_autotests.repository.User;
import com.application.app_for_autotests.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.findAllUsers();
        if (users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createUser(@RequestBody User user) {
        ApiResponse response = userService.create(user);
        HttpStatus httpStatus = response.isSuccess() ? HttpStatus.CREATED : HttpStatus.UNPROCESSABLE_ENTITY;
        return ResponseEntity.status(httpStatus).body(response);
    }

    @DeleteMapping(path = "{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable(name = "id") Long id) {
        ApiResponse response = userService.delete(id);
        HttpStatus resultStatus = response.isSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
        return ResponseEntity.status(resultStatus).body(response);

    }
}
