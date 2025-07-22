package com.application.app_for_autotests.service;

import com.application.app_for_autotests.model.ApiResponse;
import com.application.app_for_autotests.repository.User;
import com.application.app_for_autotests.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public ApiResponse  create(User user) {
        Optional<User> optionalUser = userRepository.findByEmail(user.getEmail());
        if (optionalUser.isPresent()) {
            return new ApiResponse (false, "User с таким email уже существует");
        }
        user.setAge(Period.between(user.getBirthday(), LocalDate.now()).getYears());
        userRepository.save(user);
        return new ApiResponse(true, "User создан");
    }

    public ApiResponse delete(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            return new ApiResponse(false, "User с таким id: " + id + " не существует");
        }
        userRepository.deleteById(id);
        return new ApiResponse(true, "User с id " + id + " успешно удален");

    }
}
