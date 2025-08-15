package com.easyrecruiter.auth.controller;

import com.easyrecruiter.auth.entity.Profile;
import com.easyrecruiter.auth.service.ProfileServiceImpl;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileController {
    private final ProfileServiceImpl profileService;

    ProfileController(ProfileServiceImpl profileService) {
        this.profileService = profileService;
    }

    @PostMapping("v1/api/profile/create")
    public String createProfile(@RequestBody Profile profile) {
         profileService.createProfile(profile);
        return "Profile created successfully";
    }
}