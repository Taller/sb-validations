package com.github.taller.sbvlaidations.validators.chain01;

import com.github.taller.sbvlaidations.dto.ValidationDto;
import com.github.taller.sbvlaidations.validators.IChain01Validator;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(20)
@Component
public class DocumentValidator implements IChain01Validator {
    @Override
    public void validate(ValidationDto validationDto) {

    }
}
