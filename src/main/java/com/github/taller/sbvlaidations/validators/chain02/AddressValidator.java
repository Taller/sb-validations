package com.github.taller.sbvlaidations.validators.chain02;

import com.github.taller.sbvlaidations.dto.ValidationDto;
import com.github.taller.sbvlaidations.dto.ValidationResult;
import com.github.taller.sbvlaidations.dto.ValidationResultDto;
import com.github.taller.sbvlaidations.validators.IChain02Validator;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.function.Predicate;

@Order(20)
@Component
public class AddressValidator implements IChain02Validator {
    @Override
    public void validate(ValidationDto validationDto) {

    }

    @Override
    public boolean isApplicable(ValidationDto validationDto) {
        Predicate<ValidationResultDto> hasErrorsPredicate
                = dto -> dto.validationResult() == ValidationResult.ERROR
                && dto.clazz() == com.github.taller.sbvlaidations.validators.chain02.NameValidator.class;
        boolean hasErrors = validationDto.getValidationResultDtoList().stream()
                .anyMatch(hasErrorsPredicate);

        return !hasErrors;
    }
}
