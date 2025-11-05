package com.github.taller.sbvlaidations.validators;

import com.github.taller.sbvlaidations.dto.ValidationDto;

public interface IChain02Validator extends IValidator {
    default boolean isApplicable(ValidationDto validationDto) {
        return true;
    }
}
