package com.application.app_for_autotests.controller;

import com.application.app_for_autotests.model.ApiResponse;
import com.application.app_for_autotests.repository.User;
import com.application.app_for_autotests.service.UserService;
import jakarta.websocket.server.PathParam;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/users")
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

    @GetMapping(path = "{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        Optional<User> optionalUser = userService.findUserById(id);
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(false, "User с таким id: " + id + " не найден"));
        }
        return ResponseEntity.ok(optionalUser.get());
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

    @PutMapping(path = "{id}")
    public ResponseEntity<ApiResponse> updateUser(
            @PathVariable Long id,
            @RequestBody User user) {
        ApiResponse response = userService.updateUser(id, user.getEmail(), user.getName(), user.getBirthday());
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(response);
    }

}
