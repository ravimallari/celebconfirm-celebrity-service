package com.celebconfirm.celebrityservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class ProfileDto {
    private UUID id;
    private String type;
    private String name;
    private String email;
}
