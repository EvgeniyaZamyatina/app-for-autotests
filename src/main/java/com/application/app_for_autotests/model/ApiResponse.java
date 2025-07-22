package com.application.app_for_autotests.model;

public class ApiResponse {
    private String message; // Текст сообщения
    private boolean success; // Успех или ошибка

    // Конструктор
    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // Геттеры (обязательны для работы Spring)
    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return success;
    }
}
