package com.easyrecruiter.auth.service;

import com.easyrecruiter.auth.entity.Profile;

public interface ProfileService {
    /**
     * Retrieves a Profile by its ID.
     *
     * @param id the ID of the Profile to retrieve
     * @return the Profile with the specified ID, or null if not found
     */
    Profile getProfileById(Long id);

    /**
     * Saves a Profile to the database.
     *
     * @param profile the Profile to save
     * @return the saved Profile
     */
    String createProfile(Profile profile);
}
