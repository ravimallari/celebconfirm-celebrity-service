package com.celebconfirm.celebrityservice.controllers;

import com.celebconfirm.celebrityservice.dtos.ProfileDto;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.Profile;
import com.celebconfirm.celebrityservice.repos.ProfileRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/profiles")
public class ProfileController {

    private final ProfileRepo profileRepo;

    public ProfileController(ProfileRepo profileRepo) {
        this.profileRepo = profileRepo;
    }

    @GetMapping
    public List<ProfileDto> getAllProfiles() {
        List<ProfileDto> dtos = new ArrayList<>();
        for (Profile profile : profileRepo.findAll()) {
            String type = profile instanceof Celebrity ? "CELEBRITY" : "MARKETING_COMPANY";
            dtos.add(new ProfileDto(profile.getId(), type, profile.getName(), profile.getEmail()));
        }
        return dtos;
    }
}
