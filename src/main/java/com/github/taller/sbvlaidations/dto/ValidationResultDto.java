package com.github.taller.sbvlaidations.dto;

public record ValidationResultDto(ValidationResult validationResult, String message) {
    public static ValidationResultDto info(String message) {
        return new ValidationResultDto(ValidationResult.INFO, message);
    }

    public static ValidationResultDto warn(String message) {
        return new ValidationResultDto(ValidationResult.WARNING, message);
    }

    public static ValidationResultDto error(String message) {
        return new ValidationResultDto(ValidationResult.ERROR, message);
    }
}
