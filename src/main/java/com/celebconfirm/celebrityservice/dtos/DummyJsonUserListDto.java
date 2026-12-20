package com.celebconfirm.celebrityservice.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DummyJsonUserListDto {
    private List<DummyJsonUserDto> users;
    private Integer total;
}
