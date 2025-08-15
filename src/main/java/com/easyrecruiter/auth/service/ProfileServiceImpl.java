package com.easyrecruiter.auth.service;

import com.easyrecruiter.auth.entity.Education;
import com.easyrecruiter.auth.entity.Experience;
import com.easyrecruiter.auth.entity.Profile;
import com.easyrecruiter.auth.repo.EducationRepo;
import com.easyrecruiter.auth.repo.ExperienceRepo;
import com.easyrecruiter.auth.repo.ProfileRepo;
import com.easyrecruiter.auth.repo.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepo profileRepo;
    private final UserRepo userRepo;

    private final EducationRepo educationRepo;

    private final ExperienceRepo experienceRepo;
    ProfileServiceImpl(ProfileRepo profileRepo, UserRepo userRepo,
                       EducationRepo educationRepo, ExperienceRepo experienceRepo) {
        this.profileRepo = profileRepo;
        this.userRepo = userRepo;
        this.educationRepo = educationRepo;
        this.experienceRepo = experienceRepo;
    }

    @Override
    public Profile getProfileById(Long id) {
        Optional<Profile> profile= profileRepo.findById(id);
        return profile.orElse(null);
    }

    @Override
    public String createProfile(Profile profile) {
        if (profile.getUserId() == null) {
            throw new IllegalArgumentException("User ID must be provided to create a profile.");
        }

        if (!userRepo.existsById(profile.getUserId())) {
            throw new IllegalArgumentException("No user found with the given ID.");
        }

        if (profileRepo.existsById(profile.getUserId())) {
            throw new IllegalStateException("Profile already exists for this user.");
        }
        Profile convertedProfile = convertToProfile(profile);
        profileRepo.save(convertedProfile);
        return "Profile created successfully";
    }

    Profile convertToProfile(Profile profile) {
        Profile newProfile = new Profile();
        newProfile.setUserId(profile.getUserId());
        newProfile.setFullName(profile.getFullName());
        newProfile.setHeadline(profile.getHeadline());
        newProfile.setLocation(profile.getLocation());
        newProfile.setAbout(profile.getAbout());
        newProfile.setSkills(profile.getSkills());
        newProfile.setResumeFileKey(profile.getResumeFileKey());
        newProfile.setAvatarFileKey(profile.getAvatarFileKey());
        newProfile.setUpdatedAt(profile.getUpdatedAt());

        // Set education with profile reference
        List<Education> education = profile.getEducation();
        if (education != null) {
            List<Education> newEducation = education.stream()
                    .map(edu -> {
                        edu.setProfile(newProfile); // Set the profile reference
                        return edu; // Return the modified Education object
                    }).toList();
            newProfile.setEducation(newEducation);
        }

        // Set experience with profile reference
        List<Experience> experience = profile.getExperience();
        if (experience != null) {
            List<Experience> newExperience = experience.stream()
                    .map(exp -> {
                        exp.setProfile(newProfile); // Set the profile reference
                        return exp; // Return the modified Experience object
                    }).toList();
            newProfile.setExperience(newExperience);
        }

        return newProfile;
    }

}
