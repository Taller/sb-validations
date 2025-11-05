package com.github.taller.sbvlaidations.service;

import com.github.taller.sbvlaidations.dto.ValidationDto;
import com.github.taller.sbvlaidations.dto.ValidationResultDto;
import com.github.taller.sbvlaidations.testdto.NameAddressRequestDto;
import com.github.taller.sbvlaidations.validators.chain01.DocumentValidator;
import com.github.taller.sbvlaidations.validators.chain02.AddressValidator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest
class ValidatorOnServiceInvokedIntegrationTest {

    @Autowired
    private ValidatorOnService sut;

    @MockitoSpyBean
    private DocumentValidator documentValidator;
    @MockitoSpyBean
    private com.github.taller.sbvlaidations.validators.chain01.NameValidator nameValidatorChain01;

    @MockitoSpyBean
    private com.github.taller.sbvlaidations.validators.chain02.NameValidator nameValidatorChain02;
    @MockitoSpyBean
    private AddressValidator addressValidator;

    @Test
    void shouldInvokeAllValidatorsOnChain01() {
        doAnswer(invocation -> {
            List<ValidationResultDto> errors = ((ValidationDto) invocation.getArgument(0)).getValidationResultDtoList();
            errors.add(ValidationResultDto.info("Document is OK"));

            return Void.TYPE;
        })
                .when(documentValidator)
                .validate(any());

        doAnswer(invocation -> {
            List<ValidationResultDto> errors = ((ValidationDto) invocation.getArgument(0)).getValidationResultDtoList();
            errors.add(ValidationResultDto.info("Name is OK"));

            return Void.TYPE;
        })
                .when(nameValidatorChain01)
                .validate(any());

        List<ValidationResultDto> errors = sut.ValidateWithChain01(new NameAddressRequestDto());
        assertNotNull(errors);
        assertEquals(2, errors.size());
        assertEquals(ValidationResultDto.info("Name is OK"), errors.get(0));
        assertEquals(ValidationResultDto.info("Document is OK"), errors.get(1));
        verify(documentValidator, times(1))
                .validate(any());
        verify(nameValidatorChain01, times(1))
                .validate(any());
    }


    @Test
    void shouldInvokeAllValidatorsOnChain02() {
        doAnswer(invocation -> {
            List<ValidationResultDto> errors = ((ValidationDto) invocation.getArgument(0)).getValidationResultDtoList();
            errors.add(ValidationResultDto.info("Address is OK"));

            return Void.TYPE;
        })
                .when(addressValidator)
                .validate(any());

        doAnswer(invocation -> {
            List<ValidationResultDto> errors = ((ValidationDto) invocation.getArgument(0)).getValidationResultDtoList();
            errors.add(ValidationResultDto.info("Name is OK"));

            return Void.TYPE;
        })
                .when(nameValidatorChain02)
                .validate(any());

        List<ValidationResultDto> errors = sut.ValidateWithChain02(new NameAddressRequestDto());
        assertNotNull(errors);
        assertEquals(2, errors.size());
        assertEquals(ValidationResultDto.info("Name is OK"), errors.get(0));
        assertEquals(ValidationResultDto.info("Address is OK"), errors.get(1));

        verify(addressValidator, times(1))
                .validate(any());
        verify(nameValidatorChain02, times(1))
                .validate(any());
    }

    @Test
    void shouldInvokeWhichApplicableValidatorsOnChain02() {
        doAnswer(invocation -> {
            List<ValidationResultDto> errors = ((ValidationDto) invocation.getArgument(0)).getValidationResultDtoList();
            errors.add(ValidationResultDto.info("Address is OK"));

            return Void.TYPE;
        })
                .when(addressValidator)
                .validate(any());

        doAnswer(invocation -> {
            List<ValidationResultDto> errors = ((ValidationDto) invocation.getArgument(0)).getValidationResultDtoList();
            errors.add(ValidationResultDto.error("Name has ERROR"));

            return Void.TYPE;
        })
                .when(nameValidatorChain02)
                .validate(any());

        List<ValidationResultDto> errors = sut.ValidateWithChain02(new NameAddressRequestDto());
        assertNotNull(errors);
        assertEquals(1, errors.size());
        assertEquals(ValidationResultDto.error("Name has ERROR"), errors.getFirst());

        verify(addressValidator, times(0))
                .validate(any());
        verify(nameValidatorChain02, times(1))
                .validate(any());
    }
}
