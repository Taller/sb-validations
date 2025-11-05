package com.github.taller.sbvlaidations.dto;

import com.github.taller.sbvlaidations.rest.BasicRequest;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class ValidationDto {
    private BasicRequest basicRequest;
    private List<ValidationResultDto> validationResultDtoList;
}
