package com.celebconfirm.celebrityservice.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DummyJsonUserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String image;
    private Company company;
    private Address address;

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Company {
        private String title;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Address {
        private String city;
    }
}
