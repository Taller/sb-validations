package com.github.taller.sbvlaidations.validators.chain02;

import com.github.taller.sbvlaidations.dto.ValidationDto;
import com.github.taller.sbvlaidations.validators.IChain02Validator;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(10)
@Component("chain02nameValidator")
public class NameValidator implements IChain02Validator {
    @Override
    public void validate(ValidationDto validationDto) {

    }

}
