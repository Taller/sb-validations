package com.github.taller.sbvlaidations.service;

import com.github.taller.sbvlaidations.dto.ValidationDto;
import com.github.taller.sbvlaidations.dto.ValidationResultDto;
import com.github.taller.sbvlaidations.rest.BasicRequest;
import com.github.taller.sbvlaidations.validators.IChain01Validator;
import com.github.taller.sbvlaidations.validators.IChain02Validator;
import com.github.taller.sbvlaidations.validators.IValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ValidatorOnService {

    private final List<IChain01Validator> chain01Validators;
    private final List<IChain02Validator> chain02Validators;
    private final List<IValidator> allValidators;

    public List<ValidationResultDto> ValidateWithChain01(BasicRequest request) {
        var errors = new ArrayList<ValidationResultDto>();
        var validationDto = new ValidationDto()
                .setBasicRequest(request)
                .setValidationResultDtoList(errors);

        chain01Validators.forEach(chain01Validator -> {
            chain01Validator.validate(validationDto);
        });

        return errors;
    }

    public List<ValidationResultDto> ValidateWithChain02(BasicRequest request) {
        var errors = new ArrayList<ValidationResultDto>();
        var validationDto = new ValidationDto()
                .setBasicRequest(request)
                .setValidationResultDtoList(errors);

        chain02Validators.stream()
                .filter(valitator -> valitator.isApplicable(validationDto))
                .forEach(chain01Validator -> {
                    chain01Validator.validate(validationDto);
                });

        return errors;
    }

}
