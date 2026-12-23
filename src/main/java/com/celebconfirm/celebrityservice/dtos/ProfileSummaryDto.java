package com.celebconfirm.celebrityservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class ProfileSummaryDto {
    private UUID id;
    private String name;
}
