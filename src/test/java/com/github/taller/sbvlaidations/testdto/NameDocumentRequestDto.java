package com.github.taller.sbvlaidations.testdto;

import com.github.taller.sbvlaidations.rest.BasicRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class NameDocumentRequestDto extends BasicRequest {
    private String name;
    private String document;
}
