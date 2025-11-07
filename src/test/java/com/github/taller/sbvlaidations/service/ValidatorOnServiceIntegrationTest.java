package com.github.taller.sbvlaidations.service;

import com.github.taller.sbvlaidations.validators.IChain01Validator;
import com.github.taller.sbvlaidations.validators.chain01.DocumentValidator;
import com.github.taller.sbvlaidations.validators.chain02.AddressValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.util.ReflectionTestUtils.getField;

@SpringBootTest
class ValidatorOnServiceIntegrationTest {

    @Autowired
    private ValidatorOnService sut;

    @Test
    @DisplayName("Checking applicationContext, to be sure chain01Validators contains beans from chain01 in expected order.")
    void chain01Verifier() {
        List<IChain01Validator> chain01 = (List<IChain01Validator>) getField(sut, "chain01Validators");

        assertNotNull(chain01);
        assertEquals(2, chain01.size());
        assertInstanceOf(com.github.taller.sbvlaidations.validators.chain01.NameValidator.class, chain01.getFirst());
        assertInstanceOf(DocumentValidator.class, chain01.get(1));
    }

    @Test
    @DisplayName("Checking applicationContext, to be sure chain02Validators contains beans from chain02 in expected order.")
    void chain02Verifier() {
        List<IChain01Validator> chain01 = (List<IChain01Validator>) getField(sut, "chain02Validators");

        assertNotNull(chain01);
        assertEquals(2, chain01.size());
        assertInstanceOf(com.github.taller.sbvlaidations.validators.chain02.NameValidator.class, chain01.getFirst());
        assertInstanceOf(AddressValidator.class, chain01.get(1));
    }
}
