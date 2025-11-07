package com.github.taller.sbvlaidations.dto;

public record ValidationResultDto(ValidationResult validationResult, Class<?> clazz, String message) {
    public static ValidationResultDto info(Class<?> clazz, String message) {
        return new ValidationResultDto(ValidationResult.INFO, clazz, message);
    }

    public static ValidationResultDto warn(Class<?> clazz, String message) {
        return new ValidationResultDto(ValidationResult.WARNING, clazz, message);
    }

    public static ValidationResultDto error(Class<?> clazz, String message) {
        return new ValidationResultDto(ValidationResult.ERROR, clazz, message);
    }
}
