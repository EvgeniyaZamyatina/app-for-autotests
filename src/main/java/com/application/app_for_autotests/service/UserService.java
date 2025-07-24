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

    public Optional<User> findUserById(Long id) {
        return userRepository.findById(id);
    }

    public ApiResponse create(User user) {
        Optional<User> optionalUser = userRepository.findByEmail(user.getEmail());
        if (optionalUser.isPresent()) {
            return new ApiResponse(false, "User с таким email уже существует");
        }
        user.setAge(Period.between(user.getBirthday(), LocalDate.now()).getYears());
        userRepository.save(user);
        return new ApiResponse(true, "User "+ user.getName() + " создан");
    }

    public ApiResponse delete(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            return new ApiResponse(false, "User с таким id: " + id + " не существует");
        }
        userRepository.deleteById(id);
        return new ApiResponse(true, "User с id: " + id + " успешно удален");

    }

    public ApiResponse updateUser(Long id, String email, String name, LocalDate birthday) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            return new ApiResponse(false, "User с таким id: " + id + " не существует");
        }

        User user = optionalUser.get();
        boolean updated = false;

        if (email != null && !email.isEmpty() && !email.equals(user.getEmail())) {
            Optional<User> foundByEmail = userRepository.findByEmail(email);
            if (foundByEmail.isPresent()) {
                return new ApiResponse(false, "User с таким email уже существует");
            }
            user.setEmail(email);
            updated = true;
        }

        if (name != null && !name.isEmpty() && !name.equals(user.getName())) {
            user.setName(name);
            updated = true;
        }

        if (birthday != null && !birthday.equals(user.getBirthday())) {
            user.setBirthday(birthday);
            user.setAge(Period.between(birthday, LocalDate.now()).getYears());
            updated = true;
        }

        if (updated) {
            userRepository.save(user);
            return new ApiResponse(true, "Данные пользователя обновлены");
        }

        return new ApiResponse(false, "Нет изменений для обновления");
    }

}
